package www.njtech.tliaswebmanagement.service.impl;
import java.util.concurrent.ThreadLocalRandom;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import www.njtech.tliaswebmanagement.anno.Log;
import www.njtech.tliaswebmanagement.mapper.DeptMapper;
import www.njtech.tliaswebmanagement.pojo.Dept;
import www.njtech.tliaswebmanagement.pojo.DeptQuery;
import www.njtech.tliaswebmanagement.pojo.PageResult;
import www.njtech.tliaswebmanagement.service.DeptService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;// 字符串模板，用于操作 Redis 字符串数据(默认使用 JSON 序列化)
    @Autowired
    private ObjectMapper objectMapper;// JSON 序列化工具(翻译工具)
    private static final String DEPT_CACHE_KEY = "tlias:dept:list";// 缓存键
    int expireTime=30+ThreadLocalRandom.current().nextInt(5);// 随机 10-40 分钟过期时间
    // 单个部门缓存的 Key 前缀（与列表的 DEPT_CACHE_KEY 区分开）
    private static final String DEPT_ITEM_KEY_PREFIX = "tlias:dept:id:";
    @Override
    public List<Dept> findall() {
        // 从 Redis 中查询部门列表

        try {
            // 从 Redis 中查询部门列表
            String json = stringRedisTemplate.opsForValue().get(DEPT_CACHE_KEY);
            if (StringUtils.hasLength(json)) {
                log.info("命中缓存，查询部门列表");
                // 将 JSON 字符串反序列化为 List<Dept>
                //new TypeReference<List<Dept>>() {} 是一个匿名内部类型，用于指定目标类型为 List<Dept>
                return objectMapper.readValue(json, new TypeReference<List<Dept>>() {
                });// 反序列化 JSON 字符串为 List<Dept>
            }
        }catch (Exception e) {
            log.error("查询部门列表失败", e);
        }
        log.info("未命中缓存，查询部门列表失败，从数据库查询部门列表");
        List<Dept> deptList = deptMapper.findAll();
        // 将查询结果序列化为 JSON 写入 Redis，并设置 30 分钟过期时间
        try {
            String cacheValue = objectMapper.writeValueAsString(deptList);
            stringRedisTemplate.opsForValue().set(DEPT_CACHE_KEY, cacheValue,expireTime, TimeUnit.MINUTES);

        }catch (Exception e) {
            log.error("写入缓存失败", e);
        }
        return deptList;
    }

    @Override
    public void delete(Integer id) {
        deptMapper.deleteById(id);
        stringRedisTemplate.delete(DEPT_CACHE_KEY);
    }

    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
        stringRedisTemplate.delete(DEPT_CACHE_KEY);
    }

    @Override
    public Dept getById(Integer id) {
        String cacheKey = DEPT_ITEM_KEY_PREFIX + id;
        // 从 Redis 中查询部门详情
        try {
            String json = stringRedisTemplate.opsForValue().get(cacheKey);
            if (json != null) {
                //情况b：命中空值
                { if(json.isEmpty()){
                    log.info("命中空缓存，id={}",id);
                    return null;
                }
                    //情况a：命中缓存，查询部门详情
                    log.info("命中缓存，查询部门详情");
                    return objectMapper.readValue(json, Dept.class);// 反序列化 JSON 字符串为 Dept


                }
            }
            }catch (Exception e) {
                log.error("读取缓存失败，降级查询数据库，id={}",id, e);
        }
        // 从数据库查询部门详情
        log.info("未命中缓存，查询部门详情失败，从数据库查询部门详情");
        Dept dept = deptMapper.getById(id);
        // 将查询结果序列化为 JSON 写入 Redis，并设置 30 分钟过期时间
        try {

            stringRedisTemplate.opsForValue().set(cacheKey,"",expireTime, TimeUnit.MINUTES);
        }catch (Exception e) {
            log.error("写入缓存失败", e);
        }
        return dept;
    }

    @Override
    @Log
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateById(dept);
        stringRedisTemplate.delete(DEPT_CACHE_KEY);
    }

    @Override
    public PageResult findPage(DeptQuery query) {
        PageHelper.startPage(query.getPage(), query.getPageSize());
        List<Dept> deptList = deptMapper.findPage(query);
        Page<Dept> p = (Page<Dept>) deptList;
        return new PageResult(p.getTotal(), p.getResult());
    }
}
