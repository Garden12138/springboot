package com.garden.transfer;

import com.garden.entity.TestEntity;
import com.garden.vo.TestVo;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * 拷贝接口
 * Created by Garden on 2020-10-07 11:06
 */
@Mapper
public interface TestTransfer {

    /**
     * entity拷贝至vo
     * @param testEntityList
     * @return
     */
    List<TestVo> entityToVo (List<TestEntity> testEntityList);

}
