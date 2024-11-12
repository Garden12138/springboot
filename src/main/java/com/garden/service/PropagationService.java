package com.garden.service;

import com.garden.entity.User;
import com.garden.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Garden
 * @date: 2024/10/30 16:51
 */
@Service
public class PropagationService {

    @Autowired
    private UserMapper userMapper;

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = RuntimeException.class)
    public void saveAndThrowRuntimeExceptionByRequiredPropagation(User user) {
        userMapper.insert(user);
        throw new RuntimeException("saveAndThrowRuntimeExceptionByRequiredPropagation happened...");
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = RuntimeException.class)
    public void saveAndThrowRuntimeExceptionByRequiredNewPropagation(User user) {
        userMapper.insert(user);
        throw new RuntimeException("saveAndThrowRuntimeExceptionByRequiredNewPropagation happened...");
    }

    @Transactional(propagation = Propagation.SUPPORTS, rollbackFor = RuntimeException.class)
    public void saveAndThrowRuntimeExceptionBySupportsPropagation(User user) {
        userMapper.insert(user);
        throw new RuntimeException("saveAndThrowRuntimeExceptionBySupportsPropagation happened...");
    }

    @Transactional(propagation = Propagation.NOT_SUPPORTED, rollbackFor = RuntimeException.class)
    public void saveAndThrowRuntimeExceptionByNotSupportedPropagation(User user) {
        userMapper.insert(user);
        throw new RuntimeException("saveAndThrowRuntimeExceptionByNotSupportedPropagation happened...");
    }

    @Transactional(propagation = Propagation.MANDATORY, rollbackFor = RuntimeException.class)
    public void saveAndThrowRuntimeExceptionByMandatoryPropagation(User user) {
        userMapper.insert(user);
        throw new RuntimeException("saveAndThrowRuntimeExceptionByMandatoryPropagation happened...");
    }

    @Transactional(propagation = Propagation.NEVER, rollbackFor = RuntimeException.class)
    public void saveAndThrowRuntimeExceptionByNeverPropagation(User user) {
        userMapper.insert(user);
        throw new RuntimeException("saveAndThrowRuntimeExceptionByNeverPropagation happened...");
    }

    @Transactional(propagation = Propagation.NESTED, rollbackFor = RuntimeException.class)
    public void saveByNeverPropagation(User user) {
        userMapper.insert(user);
    }

    @Transactional(propagation = Propagation.NESTED, rollbackFor = RuntimeException.class)
    public void saveAndThrowRuntimeExceptionByNestedPropagation(User user) {
        userMapper.insert(user);
        throw new RuntimeException("saveAndThrowRuntimeExceptionByNestedPropagation happened...");
    }

}
