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
        user.setId(1000L);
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
        user.setId(1001L);
        userMapper.insert(user);
        try {
            user.setId(1002L);
            propagationService.saveAndThrowRuntimeExceptionByRequiredPropagation(user);
        } catch (Exception e) {
            System.out.println("捕获异常，防止内部异常影响观察结果！");
        }
        return "success";
    }

    /**
     * requiredNew传播机制-事务不存在则创建新的事务-插入回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/requiredNew/noExistTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/requiredNew/noExistTransaction")
    public String requiredNewNoExistTransaction(@RequestBody User user) {
        user.setId(1003L);
        propagationService.saveAndThrowRuntimeExceptionByRequiredNewPropagation(user);
        return "success";
    }

    /**
     * requiredNew传播机制-事务存在则先挂起，然后创建新的事务-前者不回滚，后者回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/requiredNew/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/requiredNew/existTransaction")
    @Transactional
    public String requiredNewExistTransaction(@RequestBody User user) {
        user.setId(1004L);
        userMapper.insert(user);
        try {
            user.setId(1005L);
            propagationService.saveAndThrowRuntimeExceptionByRequiredNewPropagation(user);
        } catch (Exception e) {
            System.out.println("捕获异常，防止内部异常影响观察结果！");
        }
        return "success";
    }

    /**
     * supports传播机制-事务不存在则不使用事务-插入不回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/supports/noExistTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/supports/noExistTransaction")
    public String supportsNoExistTransaction(@RequestBody User user) {
        user.setId(1006L);
        propagationService.saveAndThrowRuntimeExceptionBySupportsPropagation(user);
        return "success";
    }

    /**
     * supports传播机制-事务存在则使用已存在事务-两次插入都回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/supports/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/supports/existTransaction")
    @Transactional
    public String supportsExistTransaction(@RequestBody User user) {
        user.setId(1007L);
        userMapper.insert(user);
        try {
            user.setId(1008L);
            propagationService.saveAndThrowRuntimeExceptionBySupportsPropagation(user);
        } catch (Exception e) {
            System.out.println("捕获异常，防止内部异常影响观察结果！");
        }
        return "success";
    }

    /**
     * notSupported传播机制-事务不存在则不使用事务-插入不回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/notSupported/noExistTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/notSupported/noExistTransaction")
    public String notSupportedNoExistTransaction(@RequestBody User user) {
        user.setId(1009L);
        propagationService.saveAndThrowRuntimeExceptionByNotSupportedPropagation(user);
        return "success";
    }

    /**
     * notSupported传播机制-事务存在则先挂起事务，不使用事务运行，最后恢复事务-前者插入回滚，后者插入不回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/notSupported/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/notSupported/existTransaction")
    @Transactional
    public String notSupportedExistTransaction(@RequestBody User user) {
        user.setId(1010L);
        userMapper.insert(user);
        try {
            user.setId(1011L);
            propagationService.saveAndThrowRuntimeExceptionByNotSupportedPropagation(user);
        } catch (Exception e) {
            System.out.println("捕获异常，防止内部异常影响观察结果！");
        }
        throw new RuntimeException("notSupportedExistTransaction happened...");
    }

    /**
     * mandatory传播机制-事务不存在，抛出异常
     *
     * curl -X POST http://localhost:8081/springboot/propagation/mandatory/noExistTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/mandatory/noExistTransaction")
    public String mandatoryNoExistTransaction(@RequestBody User user) {
        user.setId(1012L);
        propagationService.saveAndThrowRuntimeExceptionByMandatoryPropagation(user);
        return "success";
    }

    /**
     * mandatory传播机制-事务存在则使用已存在事务-两次插入都回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/mandatory/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/mandatory/existTransaction")
    @Transactional
    public String mandatoryExistTransaction(@RequestBody User user) {
        user.setId(1013L);
        userMapper.insert(user);
        try {
            user.setId(1014L);
            propagationService.saveAndThrowRuntimeExceptionByMandatoryPropagation(user);
        } catch (Exception e) {
            System.out.println("捕获异常，防止内部异常影响观察结果！");
        }
        return "success";
    }

    /**
     * never传播机制-事务不存在则不使用事务-插入不回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/never/noExistTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/never/noExistTransaction")
    public String neverNoExistTransaction(@RequestBody User user) {
        user.setId(1015L);
        propagationService.saveAndThrowRuntimeExceptionByNeverPropagation(user);
        return "success";
    }

    /**
     * never传播机制-事务存在则抛出异常-前者插入回滚，后者抛出异常
     *
     * curl -X POST http://localhost:8081/springboot/propagation/never/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/never/existTransaction")
    @Transactional
    public String neverExistTransaction(@RequestBody User user) {
        user.setId(1016L);
        userMapper.insert(user);
        user.setId(1017L);
        propagationService.saveByNeverPropagation(user);
        return "success";
    }

    /**
     * nested传播机制-事务不存在则创建新的事务-插入回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/nested/noExistTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/nested/noExistTransaction")
    public String nestedNoExistTransaction(@RequestBody User user) {
        user.setId(1018L);
        propagationService.saveAndThrowRuntimeExceptionByNestedPropagation(user);
        return "success";
    }

    /**
     * nested传播机制-事务存在则先挂起，然后嵌套新的事务-前者不回滚，后者回滚
     *
     * curl -X POST http://localhost:8081/springboot/propagation/nested/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/nested/existTransaction")
    @Transactional
    public String nestedExistTransaction(@RequestBody User user) {
        user.setId(1019L);
        userMapper.insert(user);
        try {
            user.setId(1020L);
            propagationService.saveAndThrowRuntimeExceptionByNestedPropagation(user);
        } catch (Exception e) {
            System.out.println("捕获异常，防止内部异常影响观察结果！");
        }
        return "success";
    }

}
