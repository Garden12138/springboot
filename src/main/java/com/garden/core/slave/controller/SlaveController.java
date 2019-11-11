package com.garden.core.slave.controller;


import com.garden.core.master.entity.MasterEntity;
import com.garden.core.slave.entity.SlaveEntity;
import com.garden.core.slave.mapper.SlaveMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.garden.core.slave.service.SlaveService;
import lombok.extern.slf4j.Slf4j;

import java.util.List;


/**
 * 
 *
 * @author Garden
 * @version 1.0
 * @date 2019-11-11 11:14:31
 */
@Slf4j
@RestController
@RequestMapping("/api/slave")
public class SlaveController {

    @Autowired
    private SlaveService slaveService;

    @Autowired
    private SlaveMapper slaveMapper;

    @GetMapping("/list")
    public List<SlaveEntity> getList(){
        return slaveService.list();
//        return slaveMapper.getEntityList();
    }

}
