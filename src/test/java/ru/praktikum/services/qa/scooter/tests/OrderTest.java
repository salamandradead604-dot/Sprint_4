package ru.praktikum.services.qa.scooter.tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.praktikum.services.qa.scooter.pages.*;

import static ru.praktikum.services.qa.scooter.constants.TestData.ORDER_FORM_CREDENTIALS;

@RunWith(Parameterized.class)
public class OrderTest extends BaseTest {

    private final String name;
    private final String surname;
    private final String address;
    private final String metroStation;
    private final String phone;

    public OrderTest(String name, String surname, String address, String metroStation, String phone) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
    }

    @Parameterized.Parameters(name = "Заказ для: {0} {1} (Метро: {3})")
    public static Object[][] getCredentials() {
        return ORDER_FORM_CREDENTIALS;
    }

    @Test
    public void orderScooterFromHeaderPositiveTest() {
        // Точка входа 1: Кнопка "Заказать" в хедере
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickTopOrderButton();

        // Заполняем первую форму
        OrderFormPage orderFormPage = new OrderFormPage(driver);
        orderFormPage.fillOrderForm(name, surname, address, metroStation, phone);
        orderFormPage.clickNext();

        // Заполняем вторую форму (обязательные поля)
        AboutOrderPage aboutOrderPage = new AboutOrderPage(driver);
        aboutOrderPage.fillRequiredFields();
        aboutOrderPage.clickOrder();

        // Подтверждаем заказ
        OrderConfirmationModalPage confirmModal = new OrderConfirmationModalPage(driver);
        confirmModal.waitForLoadAndClickYes();

        // Проверяем успешное оформление
        SuccessfulOrderModalPage successModal = new SuccessfulOrderModalPage(driver);
        successModal.waitForLoadModalPageHeader();

        // Тут мы проверяем, что модалка с успехом появилась (это ожидаемое поведение, но помним про баг в Chrome)
        Assert.assertTrue("Не появилось окно успешного оформления заказа",
                driver.findElement(org.openqa.selenium.By.xpath(".//*[text() = 'Заказ оформлен']")).isDisplayed());
    }

    @Test
    public void orderScooterFromBottomPositiveTest() {
        // Точка входа 2: Кнопка "Заказать" внизу страницы
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickBottomOrderButton();

        // Заполняем первую форму
        OrderFormPage orderFormPage = new OrderFormPage(driver);
        orderFormPage.fillOrderForm(name, surname, address, metroStation, phone);
        orderFormPage.clickNext();

        // Заполняем вторую форму (обязательные поля)
        AboutOrderPage aboutOrderPage = new AboutOrderPage(driver);
        aboutOrderPage.fillRequiredFields();
        aboutOrderPage.clickOrder();

        // Подтверждаем заказ
        OrderConfirmationModalPage confirmModal = new OrderConfirmationModalPage(driver);
        confirmModal.waitForLoadAndClickYes();

        // Проверяем успешное оформление
        SuccessfulOrderModalPage successModal = new SuccessfulOrderModalPage(driver);
        successModal.waitForLoadModalPageHeader();

        Assert.assertTrue("Не появилось окно успешного оформления заказа",
                driver.findElement(org.openqa.selenium.By.xpath(".//*[text() = 'Заказ оформлен']")).isDisplayed());
    }
}