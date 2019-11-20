package com.garden.core.activiti.controller;

import com.garden.core.activiti.base.R;
import com.garden.core.activiti.service.ActInstanceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 流程实例管理控制器
 * Created by Garden on 2019/11/20.
 */
@Slf4j
@RestController
@RequestMapping("/act/instance")
public class ActInstanceController {

    @Autowired
    private ActInstanceService actInstanceService;

    /**
     * 完成审批
     * @param taskId
     * @return
     */
    @GetMapping("/complete/{taskId}")
    public R complete(@PathVariable("taskId") String taskId){
        actInstanceService.complete(null,taskId);
        return R.ok();
    }

}
