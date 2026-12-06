package ru.praktikum.services.qa.scooter.pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExternalPage {

    private WebDriver driver;

    public ExternalPage(WebDriver driver) {
        this.driver = driver;
    }

    // Переход в новое окно
    public void switchToNewWindow() {
        String originalWindow = driver.getWindowHandle();
        // Ждём, пока появится второе окно
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    // Получение URL страницы
    public String getPageUrl() {
        return driver.getCurrentUrl();
    }
}