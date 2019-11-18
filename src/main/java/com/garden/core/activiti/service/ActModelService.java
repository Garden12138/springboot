package com.garden.core.activiti.service;

import com.garden.core.activiti.dto.ModelDto;

import java.io.UnsupportedEncodingException;

/**
 * Created by Garden on 2019/11/15.
 */
public interface ActModelService {

    /**
     * 新增模型
     * @param modelDto
     * @return
     * @version 5.2.2
     */
    String addModelBy5X(ModelDto modelDto) throws UnsupportedEncodingException;

    /**
     * 新增模型
     * @param modelDto
     * @return
     * @version 6.0.0
     */
    String addModelBy6X(ModelDto modelDto);

    /**
     * 通过模型ID部署流程
     * @param id
     * @return
     */
    String deployById(String id);

}
