package com.utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.configreader.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    protected WebDriver driver;

    public void initializeDriver() {
        // Charge la configuration
    	ConfigReader.loadConfig();
        
        // Configure le WebDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
        // Ouvre l'URL de l'application
        driver.get(ConfigReader.getProperty("url"));
    }

    public void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
