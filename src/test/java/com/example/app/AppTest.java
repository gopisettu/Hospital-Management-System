package com.example.app;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testAppClassExists() {
        App app = new App();
        assertNotNull(app);
    }
}