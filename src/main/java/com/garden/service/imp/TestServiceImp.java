package com.garden.service.imp;

import com.garden.service.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Created by Garden on 2020-10-05 20:31
 */
@Service
public class TestServiceImp implements TestService {

    public static final Logger LOGGER = LoggerFactory.getLogger(TestServiceImp.class);


    @Override
    public void test() {
        LOGGER.info("testService started up,and testing...");
    }
}
