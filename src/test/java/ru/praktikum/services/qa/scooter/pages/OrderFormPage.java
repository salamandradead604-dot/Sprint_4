package ru.praktikum.services.qa.scooter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderFormPage {

    private WebDriver driver;

    public OrderFormPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заголовок страницы "Для кого самокат"
    private By orderFormHeader = By.xpath(".//*[contains(@class, 'Order_Header') and text() = 'Для кого самокат']");

    // Поле ввода "Имя"
    private By nameField = By.xpath(".//input[contains(@placeholder, 'Имя')]");
    // Поле ввода "Фамилия"
    private By surnameField = By.xpath(".//input[contains(@placeholder, 'Фамилия')]");
    // Поле ввода "Адрес"
    private By addressField = By.xpath(".//input[contains(@placeholder, 'Адрес')]");
    // Поле ввода "Станция метро"
    private By metroField = By.xpath(".//input[contains(@placeholder, 'Станция метро')]");
    // Поле ввода "Телефон"
    private By phoneField = By.xpath(".//input[contains(@placeholder, 'Телефон')]");

    // Кнопка "Далее"
    private By nextButton = By.xpath(".//button[text() = 'Далее']");

    // Пункт выпадающего списка "Станция метро" (ТОЧНО КАК В РЕПОЗИТОРИИ)
    private By selectMetroOption = By.xpath(".//button[contains(@class, 'Order_SelectOption')]");

    // Ожидание загрузки заголовка формы "Для кого самокат"
    public void waitForLoadFormHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(orderFormHeader));
    }

    // Ввод значения в поле "Имя"
    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    // Ввод значения в поле "Фамилия"
    public void setSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    // Ввод значения в поле "Адрес"
    public void setAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    // Ввод значения в поле "Телефон"
    public void setPhone(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    // Ввод названия станции метро и её выбор в выпадающем списке
    public void chooseMetroStation(String metroStation) {
        WebElement metroInput = driver.findElement(metroField);

        // Клик по полю, чтобы список открылся (важно после скролла)
        metroInput.click();
        metroInput.sendKeys(metroStation);

        // Ждем до 10 секунд (иногда список грузится дольше)
        WebElement metroOption = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(selectMetroOption));
        metroOption.click();
    }

    // Клик по кнопке "Далее"
    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    // Объединение методов: ожидание загрузки и заполнение всех полей формы
    public void fillOrderForm(String name, String surname, String address, String metroStation, String phone) {
        waitForLoadFormHeader();
        setName(name);
        setSurname(surname);
        setAddress(address);
        chooseMetroStation(metroStation);
        setPhone(phone);
    }
}