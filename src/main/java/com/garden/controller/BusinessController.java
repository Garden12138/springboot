package com.garden.controller;

import com.garden.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Garden
 * @date: 2024/10/16 17:04
 */
@RestController
@RequestMapping("/business")
public class BusinessController {


    @Autowired
    private BusinessService businessService;

    @GetMapping("/doSomething")
    public String doSomething() throws Exception {
        return businessService.doSomething();
    }

}
