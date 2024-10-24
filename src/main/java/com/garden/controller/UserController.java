package com.garden.controller;

import com.garden.entity.User;
import com.garden.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * @author Garden
 * @date: 2024/10/23 17:26
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * curl -X POST http://localhost:8081/springboot/user/saveAndThrowCorrectCheckedException -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/saveAndThrowCorrectCheckedException")
    public String saveAndThrowCorrectCheckedException(@RequestBody User user) throws IOException {
        userService.saveAndThrowCorrectCheckedException(user);
        return "success";
    }

    /**
     * curl -X POST http://localhost:8081/springboot/user/saveAndThrowIncorrectCheckedException -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/saveAndThrowIncorrectCheckedException")
    public String saveAndThrowIncorrectCheckedException(@RequestBody User user) throws IOException {
        userService.saveAndThrowIncorrectCheckedException(user);
        return "success";
    }

    /**
     * curl -X POST http://localhost:8081/springboot/user/innerSave -H 'Content-Type: application/json' -d '{"userName": "Garden", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/innerSave")
    public String innerSave(@RequestBody User user) throws IOException {
        userService.innerSave(user);
        return "success";
    }

}
