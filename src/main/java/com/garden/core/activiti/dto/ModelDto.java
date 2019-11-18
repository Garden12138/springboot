package com.garden.core.activiti.dto;

import lombok.Data;

/**
 * 模型
 * Created by Garden on 2019/11/18.
 */
@Data
public class ModelDto {

    private String name;
    private String key;
    private String description;
    /**
     * 0为模型，3为App
     */
    private Integer modelType;

}
