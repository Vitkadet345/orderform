package ru.netology.pages;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;


public class OrderPage {
    public void setName(String name) {
        $("input[name='name']").setValue(name);
    }

    public void setPhone(String phone) {
        $("input[name='phone']").setValue(phone);
    }

    public void agreeToTerms() {
        $("input[type='checkbox']").click();
    }

    public void submit() {
        $$("button").find(text("Заказать")).click();
    }

    public String getSuccessMessage() {
        return $(".success-message").text();
    }

    public String getErrorMessage() {
        return $(".error-message").text();
    }
}
