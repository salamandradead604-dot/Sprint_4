package ru.praktikum.services.qa.scooter.tests;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

import static ru.praktikum.services.qa.scooter.constants.Url.MAIN_URL;

public class BaseTest {

    public WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(MAIN_URL);

        // Закрываем баннер куки через JS, чтобы он не мешал кликам
        try {
            WebElement cookieBtn = driver.findElement(By.xpath("//button[contains(text(), 'Принять') or contains(text(), 'Хорошо')]"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cookieBtn);
        } catch (Exception e) {
            // Баннера нет, ничего не делаем
        }
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}