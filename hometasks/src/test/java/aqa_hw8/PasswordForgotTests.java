package aqa_hw8;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PasswordForgotTests extends BaseTest{

    @Test
    public void verifyNavigationByForgotPasswordButton(){

        HomePage homePage = new HomePage(getDriver());
        homePage.clickOnUserInfoButton();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.clickOnForgotPasswordButton();

        ReminderPage reminderPage = new ReminderPage(getDriver());
        String actualReminderTitleText = reminderPage.getReminderTitle();

        Assert.assertEquals(actualReminderTitleText, "Зміна паролю");
    }

    @Test
    public void verifyContactInputOfReminderPageIsDisplayed (){
        HomePage homePage = new HomePage(getDriver());
        homePage.clickOnUserInfoButton();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.clickOnForgotPasswordButton();

        ReminderPage reminderPage = new ReminderPage(getDriver());

        Assert.assertTrue(reminderPage.contactInputIsDisplayed());

    }

}
