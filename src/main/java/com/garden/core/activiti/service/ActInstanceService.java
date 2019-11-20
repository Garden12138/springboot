package com.garden.core.activiti.service;

import java.util.Map;

/**
 * Created by Garden on 2019/11/20.
 */
public interface ActInstanceService {


    void complete(Map<String, Object> variables, String taskId);

}
