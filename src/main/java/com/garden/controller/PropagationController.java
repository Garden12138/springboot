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

    /**
     * requiredNew传播机制-死锁
     *
     * curl -X POST http://localhost:8081/springboot/propagation/requiredNewLock/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     * 个人猜想：首先外层事务新增1021记录但未提交（requiredNew传播机制使外层事务挂起），内层事务新增1021记录时触发行锁，由于外层事务一直未提交未释放锁，所以内层事务会一直等待锁直至超时。
     *
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/requiredNewLock/existTransaction")
    @Transactional
    public String requiredNewLockExistTransaction(@RequestBody User user) {
        user.setId(1021L);
        userMapper.insert(user);
        propagationService.saveAndThrowRuntimeExceptionByRequiredNewPropagation(user);
        return "success";
    }

    /**
     * nested传播机制-不死锁
     *
     * curl -X POST http://localhost:8081/springboot/propagation/nestedLock/existTransaction -H 'Content-Type: application/json' -d '{"userName": "Daemon", "age": 10}'
     * 个人猜想：外层事务与内层事务同属一个事务（因为内层事务可以读取外层事务未提交的1022记录数据，所以内层事务在新增1022记录会抛出重复主键的异常）
     * @param user
     * @return
     * @throws IOException
     */
    @PostMapping("/nestedLock/existTransaction")
    @Transactional
    public String nestedLockExistTransaction(@RequestBody User user) {
        user.setId(1022L);
        userMapper.insert(user);
        propagationService.saveAndThrowRuntimeExceptionByNestedPropagation(user);
        return "success";
    }

}
