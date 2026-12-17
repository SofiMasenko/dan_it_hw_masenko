package aqa_hw9;

import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class  LoginPage {

    private static final By FORGOT_PASSWORD = By.cssSelector("a[href*='reminder']");

    public void clickOnForgotPasswordButton (){
        $(FORGOT_PASSWORD).shouldBe(clickable, Duration.ofSeconds(10)).click();
    }
}
