package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TitleTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testTitle() {
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
        String actualTitle = driver.getTitle();
        String expectedTitle = "Hands-On Selenium WebDriver with Java";
        assertEquals(expectedTitle, actualTitle,
                "Заголовок не соответствует");
        System.out.println("Тест пройден!" + actualTitle);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
