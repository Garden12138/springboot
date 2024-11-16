package com.garden.service;

import com.garden.entity.User;
import com.garden.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Garden
 * @date: 2024/11/16 15:15
 */
@Service
public class IsolationService {

    @Autowired
    private UserMapper userMapper;

    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
    public User readUnCommit(Long id) {
        return userMapper.selectById(id);
    }
}
