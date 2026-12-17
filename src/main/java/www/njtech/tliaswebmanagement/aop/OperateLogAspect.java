package www.njtech.tliaswebmanagement.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import www.njtech.tliaswebmanagement.mapper.OperateLogMapper;
import www.njtech.tliaswebmanagement.pojo.OperateLog;
import www.njtech.tliaswebmanagement.utils.CurrentHolder;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class OperateLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    // 切入点表达式升级：只拦截加了 @Log 注解的方法
    @Around("@annotation(www.njtech.tliaswebmanagement.anno.Log)")
    public Object recordLog(ProceedingJoinPoint pjp) throws Throwable {
        // 1. 记录开始时间
        long begin = System.currentTimeMillis();

        // 2. 放行执行原始 Controller 方法，拿到返回结果
        Object result = pjp.proceed();

        // 3. 计算耗时
        long end = System.currentTimeMillis();
        long costTime = end - begin;

        // 4. 组装日志对象（从 ThreadLocal 取出操作人 ID，从 pjp 取出类名、方法名、参数）
        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(CurrentHolder.getCurrentId());
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(pjp.getTarget().getClass().getName());
        operateLog.setMethodName(pjp.getSignature().getName());
        operateLog.setMethodParams(Arrays.toString(pjp.getArgs()));
        operateLog.setReturnValue(result != null ? result.toString() : "");
        operateLog.setCostTime(costTime);

        // 5. 写入数据库
        log.info("记录操作日志：{}", operateLog);
        operateLogMapper.insert(operateLog);

        return result;
    }
}
