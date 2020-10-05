package com.garden.filter;

import com.garden.service.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;

/**
 * 过滤器1
 * 相关描述配置：过滤器名称，拦截URL，Servlet作用域（默认）
 * PS:
 *   过滤器初始化加载顺序以过滤器名称为判断标准
 *   @WebFilter扫描需在启动类加@ServletComponentScan
 * Created by Garden on 2020-10-05 11:05
 */
@WebFilter(filterName = "FilterOne",urlPatterns = {"/index"})
public class FilterOne implements Filter {

    public static final Logger LOGGER = LoggerFactory.getLogger(FilterOne.class);

    @Autowired
    private TestService testService;


    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        LOGGER.info("容器启动时初始化过滤器"+ filterConfig.getFilterName() +" ===> Filter 前置");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        LOGGER.info("容器应对请求时使用过滤器" + "FilterOne" + "===> Filter 处理中");
        testService.test();
        LOGGER.info("容器应对请求时使用过滤器" + "FilterOne" + "===> Filter 处理完毕，准备执行下一个拦截器");
        filterChain.doFilter(servletRequest,servletResponse);
    }

    @Override
    public void destroy() {
        LOGGER.info("容器销毁时销毁过滤器" + "FilterOne" + "===> Filter 后置");
    }

}
