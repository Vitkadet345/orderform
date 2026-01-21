package ru.netology.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;


public class OrderFormTest extends WebDriverSetupTest {


    @Test
    @DisplayName("Успешная отправка формы с корректными данными")
    void shouldSubmitFormWithValidData() {
        // 1. Открытие страницы
        open("http://localhost:9999");

        // 2. Заполнение полей
        $("input[name='name']").setValue("Иван Иванов");
        $("input[name='phone']").setValue("+79991234567");
        $("input[type='checkbox']").click();


        // 3. Отправка формы
        $$("button").find(text("Заказать")).click();


        // 4. Проверка результата
        $(".success-message")
                .shouldHave(text("Заявка успешно отправлена"))
                .shouldBe(visible);
    }

    @Test
    @DisplayName("Ошибка при вводе имени с цифрами")
    void shouldShowErrorForInvalidName() {
        open("http://localhost:9999");
        $("input[name='name']").setValue("Ivan123");
        $$("button").find(text("Заказать")).click();

        $(".error-message")
                .shouldHave(text("Имя указано неверно"))
                .shouldBe(visible);
    }
}
