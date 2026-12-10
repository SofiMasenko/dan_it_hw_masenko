package aqa_hw7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners (Listener.class)
public class VerifyTextsTests extends BaseTest {


    @Test(groups = "positive")

    public void verifySamsungCatalogTitle () {

        String expectedTitleText = "Смартфони і телефони Samsung";

        WebElement menuButton = getDriver().findElement(By.cssSelector("div.button-menu-main"));
        menuButton.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='menu-main active']")));

        WebElement smartphoneLinkButton = getDriver().findElement(By.cssSelector("[data-id='14']"));
        smartphoneLinkButton.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.blocks-container")));

        WebElement samsungLinkButton = getDriver().findElement(By.cssSelector("div.section-navigation__item [href='/ua/mobile/mobilnye-telefony-i-smartfony/294356/']"));
        samsungLinkButton.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.catalog-title__main")));

        WebElement titleName = getDriver().findElement(By.cssSelector("h1.catalog-title__main"));
        String actualTitleText = titleName.getText();

        Assert.assertEquals(actualTitleText, expectedTitleText);

    }

    @Test (groups = "positive")

    public void verifyFirstBonusFaqQuestion () {

        String expectedFirstQuestionText = "Що таке Мої бонусні бали?";

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='col-xs-12 col-lg-9']")));

        WebElement FAQForUsersButton = getDriver().findElement(By.cssSelector("[href='/ua/help/']"));
        FAQForUsersButton.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='container help-page']")));

        WebElement bonusProgramButton = getDriver().findElement(By.cssSelector(" [id='bonus']"));
        bonusProgramButton.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#bonus .faq-item:first-child .faq-item__title")));

        WebElement firstQuestion = getDriver().findElement(By.cssSelector("#bonus .faq-item:first-child .faq-item__title"));

        String actualFirstQuestionText = firstQuestion.getText();

        Assert.assertEquals(actualFirstQuestionText, expectedFirstQuestionText );
    }


}
