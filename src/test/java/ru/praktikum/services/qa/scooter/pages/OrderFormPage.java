package ru.praktikum.services.qa.scooter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderFormPage {

    private WebDriver driver;

    // Заголовок страницы
    private By orderFormHeader = By.xpath(".//*[contains(@class, 'Order_Header')]");

    // Поля ввода
    private By nameField = By.xpath(".//input[contains(@placeholder, 'Имя')]");
    private By surnameField = By.xpath(".//input[contains(@placeholder, 'Фамилия')]");
    private By addressField = By.xpath(".//input[contains(@placeholder, 'Адрес')]");
    private By metroField = By.xpath(".//input[contains(@placeholder, 'Станция метро')]");
    private By phoneField = By.xpath(".//input[contains(@placeholder, 'Телефон')]");

    // Кнопка "Далее"
    private By nextButton = By.xpath(".//button[text() = 'Далее']");

    // Пункт выпадающего списка "Станция метро" (пока не используем)
    private By selectMetroOption = By.xpath(".//button[contains(@class, 'Order_SelectOption')]");

    // Локатор кнопки «Понятно» на баннере куки
    private By cookieAcceptButton = By.cssSelector(".App_CookieText__1sbqp button");

    public OrderFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForLoadFormHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOf(driver.findElement(orderFormHeader)));
    }

    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void setSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    public void setAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    public void closeCookieBannerIfPresent() {
        try {
            By bannerContainer = By.cssSelector(".App_CookieText__1sbqp");

            // Проверяем, есть ли баннер на странице
            if (driver.findElements(bannerContainer).isEmpty()) {
                return; // Баннера нет — ничего не делаем
            }

            // Ждём кнопку внутри баннера
            WebElement bannerButton = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(cookieAcceptButton));

            bannerButton.click();

            // Ждём, пока баннер исчезнет
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.invisibilityOfElementLocated(bannerContainer));
        } catch (Exception e) {
            throw new RuntimeException("Не удалось закрыть баннер куки: " + e.getMessage(), e);
        }
    }

    public void chooseMetroStation(String metroStationName) {
        closeCookieBannerIfPresent();

        WebElement metroInput = driver.findElement(metroField);
        metroInput.click();

        By dropdownList = By.cssSelector(".select-search__select");
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(dropdownList));

        By stationButtonLocator = By.xpath(String.format(
                "//button[contains(@class, 'Order_SelectOption__82bhS') and .//div[contains(@class, 'Order_Text__2broi') and normalize-space(text())='%s']]",
                metroStationName
        ));

        WebElement stationButton = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(stationButtonLocator));
        stationButton.click();
    }

    public void setPhone(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    public void fillOrderForm(String name, String surname, String address, String metroStation, String phone) {
        waitForLoadFormHeader();
        setName(name);
        setSurname(surname);
        setAddress(address);
        chooseMetroStation(metroStation);
        setPhone(phone);
        clickNext();
    }
}