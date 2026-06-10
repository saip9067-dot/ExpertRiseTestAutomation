package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MainTest {

    @Test
    public void testWelcomeMessage() {
        String message = "Hello and welcome!";
        Assert.assertEquals(message, "Hello and welcome!");
    }

    @Test
    public void testLoopOutput() {
        for (int i = 1; i <= 5; i++) {
            Assert.assertTrue(i >= 1 && i <= 5, "i should be between 1 and 5");
        }
    }
}

