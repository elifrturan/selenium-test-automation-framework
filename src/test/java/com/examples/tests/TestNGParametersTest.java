package com.examples.tests;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNGParametersTest {
    @Parameters({"browser", "baseURL"})
    @Test
    public void testMethod(String browser, String baseURL) {
        System.out.println(browser);
        System.out.println(baseURL);
    }
}
