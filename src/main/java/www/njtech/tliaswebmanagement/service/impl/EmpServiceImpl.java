package www.njtech.tliaswebmanagement.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.javassist.compiler.ast.Expr;
import org.springframework.stereotype.Service;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import www.njtech.tliaswebmanagement.mapper.EmpExprMapper;
import www.njtech.tliaswebmanagement.mapper.EmpMapper;
import www.njtech.tliaswebmanagement.pojo.*;
import www.njtech.tliaswebmanagement.service.EmpService;
import www.njtech.tliaswebmanagement.utils.JwtUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageResult page(EmpQueryParam empQueryParam) {
        // 1. 从参数对象里取出页码和每页条数，设置分页
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());

        // 2. 把整个条件对象传给 Mapper 执行动态查询
        List<Emp> empList = empMapper.list(empQueryParam);

        // 3. 解析并封装结果
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult(p.getTotal(), p.getResult());
    }

    @Autowired
    private EmpExprMapper empExprMapper; // 管 emp_expr 表

    @Transactional
    @Override
    public void save(Emp emp) {
        // 1. 先把员工基本信息存入 emp 表（MyBatis 会把数据库生成的主键 id 回填到 emp 对象里）
        empMapper.insert(emp);

        // 2. 取出跟随 emp 一起传过来的工作经历列表
        List<EmpExpr> exprList = emp.getExprList();
        if (exprList != null && !exprList.isEmpty()) {
            // 给每条工作经历绑定上刚刚生成的员工 id
            for (EmpExpr expr : exprList) {
                expr.setEmpId(emp.getId()); // 把每段经历的 empId 都填成 13
            }
            // 3. 调用 EmpExprMapper 批量写入 emp_expr 表
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public void delete(List<Integer> ids) {
        // 1. 批量删除员工基本信息
        empMapper.deleteByIds(ids);
        // 2. 批量删除这些员工的工作经历
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        if (emp.getExprList() != null) {
            empExprMapper.deleteByEmpIds(List.of(emp.getId()));//list.of() 方法创建一个单元素列表，用于删除指定员工的工作经历
            if (!emp.getExprList().isEmpty()) {//判断要插入的工作经历是否为空，为空则不执行插入操作
                // 1. 又取出跟随 emp 一起传过来的工作经历列表
                List<EmpExpr> exprList = emp.getExprList();
                for (EmpExpr expr : exprList) {
                    expr.setEmpId(emp.getId()); // 把每段经历的 empId 都填成 13
                }
                empExprMapper.insertBatch(exprList);
            }
        }

    }

    @Override
    public LoginInfo login(Emp emp) {
        // 1. 根据用户名和密码查询员工信息
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        // 2. 判断是否存在该员工，存在则组装登录结果（token 留待下一步生成）
        if (e != null) {
            log.info("登录成功，员工信息：{}", e);
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());             // 换成数据库里的真实员工ID
            claims.put("username", e.getUsername()); // 换成真实用户名
            String jwt = JwtUtils.generateJwt(claims); // 一行代码生成令牌

            // 3. 把令牌装进 LoginInfo 返回给 LoginController，最终转成 JSON 给前端
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), jwt);
        }
        return null;
    }
    // 3. 登录失败返回 null
}


