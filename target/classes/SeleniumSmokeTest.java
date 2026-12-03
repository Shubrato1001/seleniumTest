package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SeleniumSmokeTest {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Headless mode is helpful when Jenkins runs as a background service without a desktop display
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    public void verifySampleSiteLoads() {
        driver.get("https://artoftesting.com/samplesiteforselenium");
        String title = driver.getTitle();
        Assert.assertTrue(title != null && !title.isBlank(), "Page title should not be empty");
    }

    @Test(dependsOnMethods = "verifySampleSiteLoads")
    public void verifyHerokuHomePage() {
        driver.get("https://the-internet.herokuapp.com/");
        String heading = driver.findElement(By.tagName("h1")).getText();
        Assert.assertEquals(heading, "Welcome to the-internet");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}