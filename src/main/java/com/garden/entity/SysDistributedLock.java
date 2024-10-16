package com.garden.entity;

import lombok.Data;

import java.util.Date;

/**
 * 系统分布式锁实体类
 *
 * @author Garden
 * @date: 2024/10/16 16:30
 */
@Data
public class SysDistributedLock {

    private Long id;
    private String lockCode;
    private Date createTime;
    private Date updateTime;

}
