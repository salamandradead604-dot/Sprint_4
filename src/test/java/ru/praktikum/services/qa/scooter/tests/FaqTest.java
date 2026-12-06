package ru.praktikum.services.qa.scooter.tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.praktikum.services.qa.scooter.pages.MainPage;

import static ru.praktikum.services.qa.scooter.constants.TestData.DROPDOWN_CREDENTIALS;

@RunWith(Parameterized.class)
public class FaqTest extends BaseTest {

    private final String accordionHeader;
    private final String accordionContent;

    public FaqTest(String accordionHeader, String accordionContent) {
        this.accordionHeader = accordionHeader;
        this.accordionContent = accordionContent;
    }

    @Parameterized.Parameters(name = "Вопрос: {0}")
    public static Object[][] getCredentials() {
        return DROPDOWN_CREDENTIALS;
    }

    @Test
    public void checkDropDownContentTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        // Скролл и клик по заголовку вопроса
        mainPage.scrollToFaqAndClick(accordionHeader);
        // Получение текста ответа
        String actualContent = mainPage.getFaqContentText(accordionHeader);
        // Сравнение ожидаемого и фактического текста
        Assert.assertEquals("Текст ответа не совпадает", accordionContent, actualContent);
    }
}