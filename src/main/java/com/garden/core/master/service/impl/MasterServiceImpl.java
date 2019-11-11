package com.garden.core.master.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.garden.core.master.mapper.MasterMapper;
import com.garden.core.master.entity.MasterEntity;
import com.garden.core.master.service.MasterService;


@Service("masterService")
public class MasterServiceImpl extends ServiceImpl<MasterMapper, MasterEntity> implements MasterService {

}
