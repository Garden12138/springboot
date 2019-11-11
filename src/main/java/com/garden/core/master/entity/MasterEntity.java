package com.garden.core.master.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


/**
 *
 * @author Garden
 * @version 1.0
 * @date 2019-11-11 11:02:12
 */
@Data
@TableName("tb_master")
public class MasterEntity{

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

}
