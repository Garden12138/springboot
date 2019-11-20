package com.garden.core.activiti.controller;

import com.garden.core.activiti.base.R;
import com.garden.core.activiti.service.ActDefService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 流程定义管理控制器
 * Created by Garden on 2019/11/20.
 */
@Slf4j
@RestController
@RequestMapping("/act/def")
public class ActDefController {

    @Autowired
    private ActDefService actDefService;

    /**
     * 发起流程实例
     * @param defId
     * @return
     */
    @GetMapping("/start/{defId}")
    public R processInstance(@PathVariable("defId") String defId){
        String instanceId = actDefService.startProcessInstance(null,defId);
        return R.ok("流程实例ID为：" + instanceId);
    }

}
