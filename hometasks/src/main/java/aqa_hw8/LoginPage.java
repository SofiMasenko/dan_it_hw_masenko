package aqa_hw8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait webDriverWait;
    private static final By FORGOT_PASSWORD = By.cssSelector("[href='/ua/reminder/']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickOnForgotPasswordButton (){
        webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(FORGOT_PASSWORD));
        WebElement forgotPasswordButton = driver.findElement(FORGOT_PASSWORD);
        forgotPasswordButton.click();
    }
}
