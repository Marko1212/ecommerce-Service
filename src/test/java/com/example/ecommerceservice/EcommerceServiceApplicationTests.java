package com.example.ecommerceservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
// Disabled so tests use the AWS database (prod profile); uncomment to use in-memory H2
// @ActiveProfiles("test")
class EcommerceServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
