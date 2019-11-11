package com.garden.core.slave.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.garden.core.slave.mapper.SlaveMapper;
import com.garden.core.slave.entity.SlaveEntity;
import com.garden.core.slave.service.SlaveService;


@Service("slaveService")
public class SlaveServiceImpl extends ServiceImpl<SlaveMapper, SlaveEntity> implements SlaveService {

}
