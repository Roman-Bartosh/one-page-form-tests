//import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginTests {
    @Test
    public void SuccessfulLogin () {

        open("https://qa-guru.github.io/one-page-form/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();

        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));

        $("[data-testid=logout-button]").click();

    }

    @Test
    //@Disabled("Login with PressEnter is not implemented yet")
     public void SuccessfulLoginWithPressEnter () {

        open("https://qa-guru.github.io/one-page-form/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));


    }
}
