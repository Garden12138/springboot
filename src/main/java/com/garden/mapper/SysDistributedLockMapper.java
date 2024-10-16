package com.garden.mapper;

import com.garden.entity.SysDistributedLock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Garden
 * @date: 2024/10/16 16:35
 */
@Mapper
public interface SysDistributedLockMapper {

    List<SysDistributedLock> getDistributedLock(@Param("lockCode") String lockCode);

}
