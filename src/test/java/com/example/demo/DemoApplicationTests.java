package com.example.demo;

import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OOP_IT_ENABLED", matches = "(?i)true")
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

}
