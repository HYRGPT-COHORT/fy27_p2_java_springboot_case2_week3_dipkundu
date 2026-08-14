// filename: ProjectServiceApplicationTests.java
package com.its.projectservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

// ✅ Uses H2 test properties — NOT MySQL!
@SpringBootTest
@ActiveProfiles("test")
class ProjectServiceApplicationTests {

    @Test
    void contextLoads() {
        // ✅ Verifies Spring context starts correctly
    }
}
