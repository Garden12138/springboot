package com.garden.interceptor;

import com.garden.service.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Created by Garden on 2020-10-05 13:59
 */
public class InterceptorOne implements HandlerInterceptor {

    public static final Logger LOGGER = LoggerFactory.getLogger(InterceptorOne.class);

    @Autowired
    private TestService testService;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        LOGGER.info("InterceptorOne ===> 前置");
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        testService.test();
        LOGGER.info("InterceptorOne ===> 后置，返回modelAndView之前");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        LOGGER.info("InterceptorOne ===> 后置，返回modelAndView之后");
    }

}
