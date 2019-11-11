package com.garden.core.slave.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * 
 * @author Garden
 * @version 1.0
 * @date 2019-11-11 11:14:31
 */
@Data
@TableName("tb_slave")
public class SlaveEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

}
