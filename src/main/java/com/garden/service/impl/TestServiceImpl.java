package com.garden.service.impl;

import com.garden.entity.TestEntity;
import com.garden.service.TestService;
import com.garden.transfer.TestTransfer;
import com.garden.vo.TestVo;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Garden on 2020-10-07 11:04
 */
@Slf4j
@Service
public class TestServiceImpl implements TestService {

    @Override
    public List<TestVo> springBeanUtils(List<TestEntity> testEntityList) {
        long beginTime = System.currentTimeMillis();
        List<TestVo> testVoList = new ArrayList<>();
        testEntityList.forEach(testEntity -> {
            TestVo testVo = new TestVo();
            org.springframework.beans.BeanUtils.copyProperties(testEntity,testVo);
            testVoList.add(testVo);
        });
        long endTime = System.currentTimeMillis();
        log.info("{}条数据，花费时间/ms：{}",testVoList.size(),(endTime - beginTime));
        return testVoList;
    }

    @Override
    public List<TestVo> apacheBeanUtils(List<TestEntity> testEntityList) {
        long beginTime = System.currentTimeMillis();
        List<TestVo> testVoList = new ArrayList<>();
        testEntityList.forEach(testEntity -> {
            TestVo testVo = new TestVo();
            try {
                org.apache.commons.beanutils.BeanUtils.copyProperties(testEntity,testVo);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e) {
                e.printStackTrace();
            }
            testVoList.add(testVo);
        });
        long endTime = System.currentTimeMillis();
        log.info("{}条数据，花费时间/ms：{}",testVoList.size(),(endTime - beginTime));
        return testVoList;
    }

    @Override
    public List<TestVo> mapStruct(List<TestEntity> testEntityList) {
        long beginTime = System.currentTimeMillis();
        List<TestVo> testVoList = Mappers.getMapper(TestTransfer.class).entityToVo(testEntityList);
        long endTime = System.currentTimeMillis();
        log.info("{}条数据，花费时间/ms：{}",testVoList.size(),(endTime - beginTime));
        return testVoList;
    }
}
