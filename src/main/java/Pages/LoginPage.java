package Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {
    private final SelenideElement loginField = $x("//input[@id='login-form-username']").as("Поле ввода логина");
    private final SelenideElement passwordField = $x("//input[@id='login-form-password']").as("Поле ввода пароля");
    private final SelenideElement enterButton = $x("//input[@id='login']").as("Кнопка Войти");

    public void LoginInJira() {
        loginField.sendKeys("AT3");
        passwordField.sendKeys("Qwerty123");
        enterButton.click();
    }
}
