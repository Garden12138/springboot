package com.garden;

import com.garden.entity.TestEntity;
import com.garden.service.TestService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class SpringbootApplicationTests {

	@Autowired
	private TestService testService;

	@Test
	public void contextLoads() {
		List<TestEntity> testEntityList = new ArrayList<>();
		for (int i = 0; i < 1000000; i++) {
			TestEntity testEntity = new TestEntity(UUID.randomUUID().toString(),UUID.randomUUID().toString(),1);
			testEntityList.add(testEntity);
		}
		log.info(">>> 开始拷贝 <<<");
		testService.springBeanUtils(testEntityList);
		testService.apacheBeanUtils(testEntityList);
		testService.mapStruct(testEntityList);
	}

}
