package com.garden.controller;

import com.garden.entity.User;
import com.garden.service.IsolationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Garden
 * @date: 2024/11/16 15:13
 */
@RestController
@RequestMapping("/isolation")
public class IsolationController {

    @Autowired
    private IsolationService isolationService;

    /**
     * 读未提交事务级别-读取到未提交的数据
     *
     * curl -X GET http://localhost:8081/springboot/isolation/readUnCommit?id=1019
     * @param id
     * @return
     */
    @GetMapping("/readUnCommit")
    public User readUnCommit(@RequestParam("id") Long id) {
        return isolationService.readUnCommit(id);
    }

    /**
     * 读已提交事务级别-前后多（两）次读取的数据不一样
     *
     * curl -X GET http://localhost:8081/springboot/isolation/readCommit?id=1019
     * @param id
     * @return
     */
    @GetMapping("/readCommit")
    public User readCommit(@RequestParam("id") Long id) {
        return isolationService.readCommit(id);
    }

    /**
     * 读已提交事务级别-前后多（两）次读取的数据不存在，但实际存在
     *
     * curl -X GET http://localhost:8081/springboot/isolation/repeatableRead?id=1020
     * @param id
     * @return
     */
    @GetMapping("/repeatableRead")
    public User repeatableRead(@RequestParam("id") Long id) {
        return isolationService.repeatableRead(id);
    }

}
