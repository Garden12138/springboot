package com.garden.stream;

import lombok.Data;

import java.util.List;

/**
 * Created by Garden on 2020/10/27.
 */
@Data
public class BookCase {

    private String name;
    private List<String> books;
    public BookCase(String name){
        this.name = name;
    }

}
