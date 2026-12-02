//import org.junit.jupiter.api.Disabled;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class LoginTests {

    @BeforeAll
        static void setUp(){
        Configuration.baseUrl = "https://qa-guru.github.io/one-page-form/";
    }

    @Test
    public void SuccessfulLogin () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();

        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
        closeWebDriver();
    }

    @Test
    //@Disabled("Login with PressEnter is not implemented yet")
     public void SuccessfulLoginWithPressEnter () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
        closeWebDriver();

    }
}
