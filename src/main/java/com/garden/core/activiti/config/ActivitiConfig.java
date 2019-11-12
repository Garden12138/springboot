package com.garden.core.activiti.config;

import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.ProcessEngineConfiguration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Activiti配置类
 * Created by Garden on 2019/11/11.
 */
@Slf4j
@Configuration
public class ActivitiConfig {

    @Value("${spring.datasource.driver-class-name}")
    private String datasourceDriver;
    @Value("${spring.datasource.url}")
    private String datasourceUrl;
    @Value("${spring.datasource.username}")
    private String username;
    @Value("${spring.datasource.password}")
    private String password;

    @Bean("activitiProcessEngine")
    public ProcessEngine getProcessEngine(){
        //获取流程引擎配置对象
        ProcessEngineConfiguration engineConfiguration = ProcessEngineConfiguration.
                createStandaloneProcessEngineConfiguration();
        //引擎配置配置数据源
        engineConfiguration.setJdbcDriver(datasourceDriver);
        engineConfiguration.setJdbcUrl(datasourceUrl);
        engineConfiguration.setJdbcUsername(username);
        engineConfiguration.setJdbcPassword(password);
        engineConfiguration.setDatabaseSchemaUpdate("true");
        log.info("=== 构建流程引擎Bean成功 ===");
        //构建流程引擎
        return engineConfiguration.buildProcessEngine();
    }

}
