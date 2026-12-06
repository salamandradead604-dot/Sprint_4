package ru.praktikum.services.qa.scooter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TrackPage {

    private WebDriver driver;

    public TrackPage(WebDriver driver) {
        this.driver = driver;
    }

    // Изображение с текстом "Такого заказа нет"
    private By orderNotFoundImg = By.xpath(".//img[@alt = 'Not found']");

    // Проверка отображения изображения "Такого заказа нет" (возвращает true/false)
    public boolean isOrderNotFoundVisible() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(orderNotFoundImg));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Получение URL страницы
    public String getPageUrl() {
        return driver.getCurrentUrl();
    }
}