package com.app.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test") // uses an in-memory H2 database
class InventoryApplicationTests {

	@Test
	void contextLoads() {
	}

}
