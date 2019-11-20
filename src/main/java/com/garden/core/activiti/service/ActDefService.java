package com.garden.core.activiti.service;

import java.util.Map;

/**
 * Created by Garden on 2019/11/20.
 */
public interface ActDefService {

    String startProcessInstance(Map<String,Object> variables, String defId);

}
