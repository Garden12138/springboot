package com.garden.service;

import com.garden.entity.User;
import com.garden.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Garden
 * @date: 2024/11/16 15:15
 */
@Slf4j
@Service
public class IsolationService {

    @Autowired
    private UserMapper userMapper;

    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
    public User readUnCommit(Long id) {
        return userMapper.selectById(id);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public User readCommit(Long id) {
        User user = userMapper.selectById(id);
        log.info("{} before another transaction update", user.toString());
        try {
            log.info("another transaction doing update...");
            Thread.sleep(30 * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        user = userMapper.selectById(id);
        log.info("{} after another transaction update", user.toString());
        return user;
    }

    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public User repeatableRead(Long id) {
        User user = userMapper.selectById(id);
        log.info("User-1020 is {}", user);
        try {
            log.info("another transaction doing insert User-1020...");
            Thread.sleep(30 * 1000);
            log.info("this transaction doing insert User-1020...");
            User iu = new User();
            iu.setId(1020L);
            iu.setUserName("Daemon");
            iu.setAge(19);
            userMapper.insert(iu);
        } catch (Exception e) {
            log.error("this transaction doing insert happen exception: {}", e.getMessage());
        }
        user = userMapper.selectById(id);
        log.info("User-1020 is {} again", user);
        return user;
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public User serializable(Long id) {
        User user = userMapper.selectById(id);
        log.info("User-1020 is {}", user);
        try {
            log.info("another transaction doing insert User-1020...");
            Thread.sleep(10 * 1000);
            log.info("this transaction doing insert User-1020...");
            User iu = new User();
            iu.setId(1020L);
            iu.setUserName("Daemon");
            iu.setAge(19);
            userMapper.insert(iu);
        } catch (Exception e) {
            log.error("this transaction doing insert happen exception: {}", e.getMessage());
        }
        user = userMapper.selectById(id);
        log.info("User-1020 is {} again", user);
        return user;
    }
}
