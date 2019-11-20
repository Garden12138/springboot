package com.garden.core.activiti.service.impl;

import com.garden.core.activiti.service.ActDefService;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Created by Garden on 2019/11/20.
 */
@Slf4j
@Service
public class ActDefServiceImpl implements ActDefService {

    @Autowired
    private RuntimeService runtimeService;

    @Override
    public String startProcessInstance(Map<String, Object> variables, String defId) {
        ProcessInstance processInstance = runtimeService.startProcessInstanceById(defId);
        return processInstance.getProcessInstanceId();
    }
}
