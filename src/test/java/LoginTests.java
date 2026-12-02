import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginTests {
    @Test
    public void SuccessfulLogin () {
        // URL https://qa-guru.github.io/one-page-form/login.html
        // Login - user1
        // Password - password1
        // click the button
        // check Welcome user1
        // Logout
        open("https://qa-guru.github.io/one-page-form/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();

        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));


    }



    //$("[name=q]").setValue("password1").pressEnter();
}
