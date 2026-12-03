//import org.junit.jupiter.api.Disabled;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class LoginTests extends TestBase {


    @Test
    public void SuccessfulAuthorization() {

        open("/login.html");
        $("[data-testid=login-form-title]").shouldHave(text("Login Form"));

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();

        $("[data-testid=login-form]").shouldNotBe(visible);
        $("[data-testid=logged-in-title]").shouldHave(text("Logged In Form"));
        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
    }

    @Test
    //@Disabled("Login with PressEnter is not implemented yet")
     public void SuccessfulAuthorizationWithPressEnter () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1"));
    }

    @Test

    public void EmptyLoginAuthorizationTest () {

        open("/login.html");

        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();

        $("[data-testid=error-message]").shouldHave(text("Login is required (minimum 3 characters)"));
    }

    @Test

    public void EmptyPasswordAuthorizationTest () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=submit-button]").click();

        $("[data-testid=error-message]").shouldHave(text("Password is required (minimum 6 characters)"));
    }

    @Test

    public void ShortLoginAuthorizationTest () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("us");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();

        $("[data-testid=error-message]").shouldHave(text("Login must be at least 3 characters"));
    }

    @Test

    public void ShortPasswordAuthorizationTest () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("passw");
        $("[data-testid=submit-button]").click();

        $("[data-testid=error-message]").shouldHave(text("Password must be at least 6 characters"));
    }

    @Test

    public void WrongLoginAuthorizationTest () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("user2");
        $("[data-testid=password-input]").setValue("password1");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(text("Wrong login or password"));

    }

    @Test

    public void WrongPasswordAuthorizationTest () {

        open("/login.html");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password2");
        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(text("Wrong login or password"));
    }

    @Test

    public void EmptyFieldAuthorizationTest () {

        open("/login.html");

        $("[data-testid=submit-button]").click();
        $("[data-testid=error-message]").shouldHave(text("Login and password are required (minimum 3 and 6 characters)"));
    }

}
