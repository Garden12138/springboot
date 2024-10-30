package com.garden.controller;

import com.garden.entity.User;
import com.garden.mapper.UserMapper;
import com.garden.service.PropagationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * 传播机制控制层
 *
 * @author Garden
 * @date: 2024/10/30 16:36
 */
@RestController
@RequestMapping("/propagation/")
public class PropagationController {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PropagationService propagationService;

    /**
     * required传播机制-事务不存在则创建新的事务-插入回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/required/noExistTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/required/noExistTransaction")
    public String requiredNoExistTransaction(@RequestBody User user) {
        propagationService.saveAndThrowRuntimeExceptionByRequiredPropagation(user);
        return "success";
    }

    /**
     * required传播机制-事务存在则使用已存在事务-两次插入都回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/required/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/required/existTransaction")
    @Transactional
    public String requiredExistTransaction(@RequestBody User user) {
        userMapper.insert(user);
        propagationService.saveAndThrowRuntimeExceptionByRequiredPropagation(user);
        return "success";
    }

}
