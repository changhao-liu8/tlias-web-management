package www.njtech.tliaswebmanagement.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import www.njtech.tliaswebmanagement.interceptor.TokenInterceptor;
@Configuration
public class WebConfig  implements WebMvcConfigurer {
    @Autowired
    private TokenInterceptor tokenInterceptor;
    // 2. 配置拦截器，将 TokenInterceptor 添加册到拦截器注册器 registry
    // addPathPatterns("/**") 表示拦截所有路径
    // excludePathPatterns("/login") 表示排除登录路径
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/login");
    }
}
