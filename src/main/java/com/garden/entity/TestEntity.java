package com.garden.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 测试实体类
 * Created by Garden on 2020-10-07 10:44
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestEntity {

    private String id;
    private String name;
    private Integer number;

}
