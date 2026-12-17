package www.njtech.tliaswebmanagement.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Component // 1. 交给 Spring 容器管理
@Aspect    // 2. 声明这是一个 AOP 切面类（监控规则写在这里）
public class TimeAspect {

    // 3. @Around 环绕通知 + execution 切入点表达式
    @Around("execution(* www.njtech.tliaswebmanagement.service.*.*(..))")
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
        // 【前置逻辑】目标方法执行前：记录开始时间
        long begin = System.currentTimeMillis();

        // 【核心放行】调用原始的目标方法（比如 deptService.list()），并接住它的返回值
        Object result = pjp.proceed();

        // 【后置逻辑】目标方法执行后：计算耗时并打印日志
        long end = System.currentTimeMillis();
        log.info("{} 执行耗时：{} ms", pjp.getSignature(), end - begin);

        // 【原样返回】必须把原始方法的返回值交出去，否则前端拿到的是 null
        return result;
    }
}