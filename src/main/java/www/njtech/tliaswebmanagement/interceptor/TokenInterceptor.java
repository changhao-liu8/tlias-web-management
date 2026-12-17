package www.njtech.tliaswebmanagement.interceptor;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import www.njtech.tliaswebmanagement.utils.CurrentHolder;
import www.njtech.tliaswebmanagement.utils.JwtUtils;

@Slf4j
@Component
public class TokenInterceptor  implements HandlerInterceptor {
    @Override
    // 1. 拦截器的 preHandle 方法，用于在请求处理前进行拦截
    //handler 是当前请求处理的控制器方法对象
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
       String token = request.getHeader("token");
       if(token==null||token.isEmpty()){
           log.info("TokenInterceptor.preHandle token is null or empty");
           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
           return false;


       }
       try {
           // 2. 解析 JWT 令牌，获取用户信息
           // 2.1 解析 JWT 令牌，返回一个 Claims 对象
           // 2.2 从 Claims 对象中获取用户信息，即员工ID
           // 2.3 将员工ID设置到 CurrentHolder 中，用于后续请求处理
           Claims claims = JwtUtils.parseJWT(token);
           Integer employeeId = Integer.valueOf(claims.get("id").toString());
           CurrentHolder.setCurrentId(employeeId);
       } catch (Exception e) {
           log.error("TokenInterceptor.preHandle token is invalid",e);
           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
           return false;

       }
        return true;
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 3. 整个请求响应完毕后，务必清理 ThreadLocal（面试高频考点：防内存泄漏）
        CurrentHolder.remove();
    }
}
