package com.garden.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * @author Garden
 * @date: 2024/10/16 16:52
 */
@Slf4j
@Service
public class BusinessService {

    @Autowired
    private SysDistributedLockService sysDistributedLockService;

    @Transactional(rollbackFor = Exception.class)
    public String doSomething() throws Exception {
        log.info("invoke doSomething()");
        if (sysDistributedLockService.tryLock("ORDER_NO_GENE")) {
            log.info("get distributed lock successful");
            log.info("generate order no: {}", UUID.randomUUID());
            Thread.sleep(15 * 1000);
        } else {
            log.info("get distributed lock failed");
            throw new Exception("doSomething failed");
        }
        return "success";
    }

}
