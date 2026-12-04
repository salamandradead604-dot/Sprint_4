package ru.praktikum.services.qa.scooter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SuccessfulOrderModalPage {

    private WebDriver driver;

    public SuccessfulOrderModalPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заголовок модального окна "Заказ оформлен"
    private By successfulOrderHeader = By.xpath(".//*[text() = 'Заказ оформлен']");
    // Текст с номером заказа
    private By successfulOrderText = By.xpath(".//*[contains(text(), 'Номер заказа')]");

    // Ожидание загрузки заголовка модального окна
    public void waitForLoadModalPageHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(driver.findElement(successfulOrderHeader)));
    }

    // Получение текста модального окна
    public String getSuccessfulOrderText() {
        return driver.findElement(successfulOrderText).getText();
    }

    // Ожидание загрузки и получение текста
    public String waitForLoadAndGetSuccessfulText() {
        waitForLoadModalPageHeader();
        return getSuccessfulOrderText();
    }
}