package com.garden.service;

import com.garden.entity.SysDistributedLock;
import com.garden.mapper.SysDistributedLockMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author Garden
 * @date: 2024/10/16 16:42
 */
@Service
public class SysDistributedLockService {

    @Autowired
    private SysDistributedLockMapper sysDistributedLockMapper;


    public boolean tryLock(String lockCode){
        List<SysDistributedLock> list = sysDistributedLockMapper.getDistributedLock(lockCode);
        return !CollectionUtils.isEmpty(list);
    }

}
