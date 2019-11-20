package com.garden.core.activiti.service.impl;

import com.garden.core.activiti.service.ActInstanceService;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Created by Garden on 2019/11/20.
 */
@Slf4j
@Service
public class ActInstanceServiceImpl implements ActInstanceService {

    @Autowired
    private TaskService taskService;

    @Override
    public void complete(Map<String, Object> variables, String taskId) {
        taskService.complete(taskId);
    }
}
