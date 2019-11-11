package com.garden.core.master.mapper;

import com.garden.core.master.entity.MasterEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 
 * 
 * @author Garden
 * @email zengjiada@foreveross.com
 * @date 2019-11-11 11:02:12
 */
@Mapper
public interface MasterMapper extends BaseMapper<MasterEntity> {

    List<MasterEntity> getEntityList();

}
