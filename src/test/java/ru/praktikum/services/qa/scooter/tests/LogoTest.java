package ru.praktikum.services.qa.scooter.tests;

import org.junit.Assert;
import org.junit.Test;
import ru.praktikum.services.qa.scooter.pages.ExternalPage;
import ru.praktikum.services.qa.scooter.pages.MainPage;

public class LogoTest extends BaseTest {

    @Test
    public void checkScooterLogo() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickTopOrderButton(); // Уходим со страницы, чтобы проверить возврат
        mainPage.clickScooterLogo();

        // Теперь используем метод из Page Object, а не driver напрямую
        Assert.assertEquals("Не перешли на главную страницу",
                "https://qa-scooter.praktikum-services.ru/", mainPage.getCurrentUrl());
    }

    @Test
    public void checkYandexLogo() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickYandexLogo();

        ExternalPage externalPage = new ExternalPage(driver);
        externalPage.switchToNewWindow();

        String url = externalPage.getPageUrl();
        Assert.assertTrue(
                "Не произошёл переход на Яндекс. Текущий URL: " + url,
                url.contains("yandex") || url.contains("ya.ru") || url.contains("dzen.ru")
        );
    }
}