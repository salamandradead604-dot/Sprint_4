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

    // Проверка, появилось ли окно успешного оформления заказа
    public boolean isSuccessfulOrderModalVisible() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(successfulOrderHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Получение текста модального окна (если понадобится в будущем)
    public String getSuccessfulOrderText() {
        return driver.findElement(successfulOrderText).getText();
    }
}