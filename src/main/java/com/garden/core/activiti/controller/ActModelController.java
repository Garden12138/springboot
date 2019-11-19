package com.garden.core.activiti.controller;

import com.garden.core.activiti.base.DataResponse;
import com.garden.core.activiti.dto.ModelDto;
import com.garden.core.activiti.service.ActModelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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


    /**
     * 新增模型
     * @param modelDto
     * @return
     * @throws Exception
     */
    @PostMapping("/add")
    public DataResponse save(@RequestBody ModelDto modelDto) throws Exception{
        String modelId = actModelService.addModel(modelDto);
        return new DataResponse(200,"success","新增模型ID为：" + modelId);
    }

    /**
     * 部署
     * @param modelId
     * @return
     */
    @GetMapping("/deploy/{modelId}")
    public String deploy(@PathVariable("modelId") String modelId){
        return actModelService.deployById(modelId);
    }

}
