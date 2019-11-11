package com.garden.core.slave.mapper;

import com.garden.core.slave.entity.SlaveEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 
 * 
 * @author Garden
 * @email zengjiada@foreveross.com
 * @date 2019-11-11 11:14:31
 */
@Mapper
public interface SlaveMapper extends BaseMapper<SlaveEntity> {

    List<SlaveEntity> getEntityList();

    List<SlaveEntity> selectList();

}
