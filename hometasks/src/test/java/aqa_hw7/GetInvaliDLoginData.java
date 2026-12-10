package aqa_hw7;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners (Listener.class)
public class GetInvaliDLoginData extends BaseTest{

    @Test (dataProvider = "invalidLoginData", dataProviderClass = TestProvider.class, groups = "negative")
    public void NegativeLoginTest  (String email, String password){

        WebElement userInfoButton = getDriver().findElement(By.cssSelector("div.user-info"));
        userInfoButton.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='content login-form']")));

        WebElement inputEmail = getDriver().findElement(By.cssSelector("[inputmode='email']"));
        inputEmail.sendKeys(email);

        WebElement inputPassword = getDriver().findElement(By.cssSelector("[autocomplete='current-password']"));
        inputPassword.sendKeys(password, Keys.ENTER);



        boolean isFormStillDisplayed = getDriver().findElement(By.cssSelector("[class='content login-form']")).isDisplayed();
        Assert.assertTrue(isFormStillDisplayed, "The user was able to log in with invalid data!");


    }
}
