package aqa_hw9;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PasswordForgotTests extends BaseTest{

    @Test
    public void verifyNavigationByForgotPasswordButton(){

        HomePage homePage = new HomePage();
        homePage.clickOnUserInfoButton();

        LoginPage loginPage = new LoginPage();
        loginPage.clickOnForgotPasswordButton();

        ReminderPage reminderPage = new ReminderPage();
        String actualReminderTitleText = reminderPage.getReminderTitle();

        Assert.assertEquals(actualReminderTitleText, "Зміна паролю");
    }

    @Test
    public void verifyContactInputOfReminderPageIsDisplayed (){
        HomePage homePage = new HomePage();
        homePage.clickOnUserInfoButton();

        LoginPage loginPage = new LoginPage();
        loginPage.clickOnForgotPasswordButton();

        ReminderPage reminderPage = new ReminderPage();

        Assert.assertTrue(reminderPage.contactInputIsDisplayed());

    }

}
