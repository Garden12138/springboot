package com.garden.service;

import com.garden.entity.TestEntity;
import com.garden.vo.TestVo;

import java.util.List;

/**
 * 测试服务，提供多种对象拷贝方法
 * Created by Garden on 2020-10-07 11:04
 */
public interface TestService {

    /**
     * Spring BeanUtils
     * @param testEntityList
     * @return
     */
    List<TestVo> springBeanUtils(List<TestEntity> testEntityList);

    /**
     *
     * Apache BeanUtils
     * @param testEntityList
     * @return
     */
    List<TestVo> apacheBeanUtils(List<TestEntity> testEntityList);

    /**
     * Map Struct
     * @param testEntityList
     * @return
     */
    List<TestVo> mapStruct(List<TestEntity> testEntityList);


}
