package com.garden.mapper;

import com.garden.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author Garden
 * @date: 2024/10/23 17:06
 */
@Mapper
public interface UserMapper {

    void insert(@Param("user") User user);

    User selectById(@Param("id") Long id);

}
