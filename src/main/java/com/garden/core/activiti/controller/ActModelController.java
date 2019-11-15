package com.garden.core.activiti.controller;

import com.garden.core.activiti.service.ActModelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 模型管理控制器
 * Created by Garden on 2019/11/15.
 */
@Slf4j
@RestController
@RequestMapping("/act/model")
public class ActModelController {

    @Autowired
    private ActModelService actModelService;

    @GetMapping("/deploy/{modelId}")
    public void deploy(@PathVariable("modelId") String modelId){
        actModelService.deployById(modelId);
    }

}
