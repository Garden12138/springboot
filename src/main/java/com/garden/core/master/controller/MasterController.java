package com.garden.core.master.controller;


import com.garden.core.master.entity.MasterEntity;
import com.garden.core.master.mapper.MasterMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.garden.core.master.service.MasterService;
import lombok.extern.slf4j.Slf4j;

import java.util.List;


/**
 * 
 *
 * @author Garden
 * @version 1.0
 * @date 2019-11-11 11:02:12
 */
@Slf4j
@RestController
@RequestMapping("/api/master")
public class MasterController {

    @Autowired
    private MasterService masterService;

    @Autowired
    private MasterMapper masterMapper;

    @GetMapping("/list")
    public List<MasterEntity> getList(){
//        return masterService.list();
        return masterMapper.getEntityList();
    }

}
