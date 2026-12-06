package ru.praktikum.services.qa.scooter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Логотип "Яндекс" в хедере
    private By yandexLogo = By.xpath("//a[contains(@class, 'Header_LogoYandex')]");
    // Логотип "Самокат" в хедере
    private By scooterLogo = By.xpath(".//img[@alt = 'Scooter']");
    // Кнопка "Статус заказа" в хедере
    private By orderStatusButton = By.xpath(".//button[text() = 'Статус заказа']");
    // Поле "Введите номер заказа" в хедере
    private By orderNumberInput = By.xpath(".//input[@placeholder = 'Введите номер заказа']");
    // Кнопка "Go!" в хедере
    private By goButton = By.xpath(".//button[text() = 'Go!']");
    // Кнопка "Заказать" в хедере (верхняя точка входа)
    private By topOrderButton = By.xpath(".//*[contains(@class, 'Header')]//button[text() = 'Заказать']");

    // Заголовок главной страницы "Самокат на пару дней"
    private By mainPageHeader = By.xpath(".//*[contains(@class, 'Home_Header') and contains(text(), 'Самокат')]");
    // Кнопка "Заказать" внизу страницы (нижняя точка входа)
    private By bottomOrderButton = By.xpath(".//*[contains(@class, 'FinishButton')]//button[text() = 'Заказать']");

    // Шаблон для заголовка пункта в разделе "Вопросы о важном" (используется в тестах FAQ)
    private String accordionHeaderXpath = ".//*[@class = 'accordion__button' and contains(text(), '%s')]";
    // Шаблон для текста ответа в разделе "Вопросы о важном"
    private String accordionContentXpath = ".//*[@class = 'accordion__item' and " + accordionHeaderXpath + "]//p";
    // Кнопка "Принять" в баннере куки
    private By acceptCookieButton = By.xpath("//button[contains(text(), 'Принять') or contains(text(), 'Хорошо')]");

    // Открытие главной страницы с закрытием баннера куки
    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
        closeCookieBannerIfPresent();
    }

    // Закрытие баннера куки через JS (чтобы не мешал)
    public void closeCookieBannerIfPresent() {
        try {
            WebElement btn = driver.findElement(acceptCookieButton);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        } catch (Exception e) {
            // Баннера нет, ничего не делаем
        }
    }

    // Открытие главной страницы
    public void openMainPage(String url) {
        driver.get(url);
    }

    // Ожидание загрузки и проверка отображения заголовка главной страницы
    public void waitForLoadHeader() {
        WebElement pageHeader = driver.findElement(mainPageHeader);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOf(pageHeader));
    }

    // Клик по верхней кнопке "Заказать"
    public void clickTopOrderButton() {
        WebElement btn = driver.findElement(topOrderButton);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.elementToBeClickable(btn));
        btn.click();
    }

    public void clickBottomOrderButton() {
        WebElement btn = driver.findElement(By.xpath("//button[contains(text(), 'Заказать') and not(contains(@class, 'Header'))]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btn);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.elementToBeClickable(btn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    // Клик по логотипу "Самокат"
    public void clickScooterLogo() {
        driver.findElement(scooterLogo).click();
    }

    // Клик по логотипу "Яндекс"
    public void clickYandexLogo() {
        driver.findElement(yandexLogo).click();
    }

    // Ввод номера заказа в поле в хедере
    public void enterOrderNumber(String orderNumber) {
        // Сначала кликаем по кнопке статуса, чтобы открылось поле
        driver.findElement(orderStatusButton).click();

        WebElement input = driver.findElement(orderNumberInput);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOf(input));
        input.sendKeys(orderNumber);
    }

    // Клик по кнопке "Статус заказа"
    public void clickOrderStatusButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderStatusButton))
                .click();
    }

    // Клик по кнопке "Go!"
    public void clickGoButton() {
        driver.findElement(goButton).click();
    }

    // Скролл и клик по заголовку пункта в "Вопросы о важном"
    public void scrollToFaqAndClick(String accordionHeaderText) {
        String xpath = String.format(accordionHeaderXpath, accordionHeaderText);
        WebElement header = driver.findElement(By.xpath(xpath));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", header);
        // Кликаем через JS, чтобы обойти возможные перекрытия
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", header);
    }

    // Получение текста ответа в "Вопросы о важном"
    public String getFaqContentText(String accordionHeaderText) {
        String xpath = String.format(accordionContentXpath, accordionHeaderText);
        WebElement content = driver.findElement(By.xpath(xpath));
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOf(content));
        return content.getText();
    }
    // Получение текущего URL страницы
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}