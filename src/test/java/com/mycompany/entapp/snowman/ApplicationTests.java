package com.mycompany.entapp.snowman;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ApplicationTests {

    @Test
    void contextLoads() {
        // Verify that the Spring application context loads successfully
        assertNotNull(this, "Application context should load");
    }
}
