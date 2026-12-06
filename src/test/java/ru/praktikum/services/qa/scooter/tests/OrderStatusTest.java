package ru.praktikum.services.qa.scooter.tests;

import org.junit.Assert;
import org.junit.Test;
import ru.praktikum.services.qa.scooter.pages.MainPage;
import ru.praktikum.services.qa.scooter.pages.TrackPage;

public class OrderStatusTest extends BaseTest {

    @Test
    public void checkWrongOrderNumber() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.enterOrderNumber("000000");
        mainPage.clickGoButton();

        TrackPage trackPage = new TrackPage(driver);
        trackPage.checkIsVisibleOrderNotFound();
        Assert.assertTrue(trackPage.getPageUrl().contains("/track?t=000000"));
    }
}