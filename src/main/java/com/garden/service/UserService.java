package com.garden.service;

import com.garden.entity.User;
import com.garden.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;

/**
 * @author Garden
 * @date: 2024/10/23 17:24
 */
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 保存以及抛出正确的检查异常，事务回滚
     *
     * @param user
     * @throws IOException
     */
    @Transactional(rollbackFor = IOException.class)
    public void saveAndThrowCorrectCheckedException(User user) throws IOException {
        userMapper.insert(user);
        throw new IOException("saveAndThrowCorrectCheckedException IOException...");
    }

    /**
     * 保存以及抛出不正确的检查异常，事务不回滚
     *
     * @param user
     * @throws IOException
     */
    @Transactional(rollbackFor = {})
    public void saveAndThrowIncorrectCheckedException(User user) throws IOException {
        userMapper.insert(user);
        throw new IOException("saveAndThrowIncorrectCheckedException IOException...");
    }

    /**
     * 内部保存
     *
     * @param user
     * @throws IOException
     */
    public void innerSave(User user) throws IOException {
        saveAndThrowCorrectCheckedException(user);
    }

}
