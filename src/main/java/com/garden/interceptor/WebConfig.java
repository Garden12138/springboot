package com.garden.interceptor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Created by Garden on 2020-10-05 14:13
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public InterceptorOne getInterceptorOne() {
        return new InterceptorOne();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(getInterceptorOne()).addPathPatterns("/index");
        registry.addInterceptor(new InterceptorTwo()).addPathPatterns("/index");
    }

}
