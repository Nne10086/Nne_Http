package org.example.MyHandlerInterrceptor;

import org.springframework.lang.Nullable;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class myHandlerInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();    //获取网址的请求路径（端口号后面的）
        HttpSession httpSession = request.getSession();  //获得session空间，储存用户信息，比如有无登录
        Object o = httpSession.getAttribute("name");  //获取用户名
        if (o != null){    //有用户名证明无需拦截
            return true;
        }
        else if(!uri.equals("/static/login.html")){    //判断是不是从登录页面进来的
            response.sendRedirect("/static/error/4xx.html");    //不是去往登录页面，说明网址错误，重新发请求跳转到404
            return false;    //拦截，当前请求终止
        }
        else{
            response.sendRedirect("/static/login.html");  //重定向,拦截后去哪里，重新发请求
            return false;
        }
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
