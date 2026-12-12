package org.example.MyHandlerInterrceptor;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration    //手动增加配置类
public class Config implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {    //加入拦截器方法
        registry.addInterceptor(new myHandlerInterceptor())    //加入拦截器
                .addPathPatterns("/**")       //拦截所有网址,被拦截了返回false
                .excludePathPatterns("/static/**" , "/login/test1" , "/error/404.html" , "/SQL/**");    //放行登录页面网址（不用登录也可看）
    }
}
