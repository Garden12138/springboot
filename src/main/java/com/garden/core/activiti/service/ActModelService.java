package com.garden.core.activiti.service;

/**
 * Created by Garden on 2019/11/15.
 */
public interface ActModelService {

    /**
     * 通过模型ID部署流程
     * @param id
     */
    void deployById(String id);

}
