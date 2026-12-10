package aqa_hw7;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.List;
@Listeners(Listener.class)
public class VerifyTitleCatalogItems extends BaseTest {

    @Test (groups = "positive")
    public void verifyRimsCatalogItems () {

        WebElement autoCategoryLink = getDriver().findElement(By.cssSelector("div.categories-section__inner a[href='/ua/auto/']"));
        autoCategoryLink.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.blocks-container")));

        WebElement rimsLinkButton = getDriver().findElement(By.cssSelector("div.blocks-container [href='/ua/auto/kolesnye-diski/']"));
        rimsLinkButton.click();

        getWait().until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("[class='list-item list-item--row']") ,  10));

        List<WebElement> itemsRims = getDriver().findElements(By.cssSelector("[class='list-item list-item--row']"));

        for(WebElement item : itemsRims){
            String hrefOfItem = item.findElement(By.cssSelector("a.item-title")).getAttribute("href");
            Assert.assertFalse(hrefOfItem.isEmpty(), "The card has an empty link.");
        }
    }

    @Test (groups = "positive")

    public void verifyAppleCatalogItems () {

        WebElement mainMenuButton = getDriver().findElement(By.cssSelector("div.button-menu-main "));
        mainMenuButton.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='menu-main active']")));

        WebElement mobileCategoryLink = getDriver().findElement(By.cssSelector("[class='menu-main__item-icon icon-section icon-section--mobile']"));
        mobileCategoryLink.click();

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.blocks-container")));

        WebElement appleLink = getDriver().findElement(By.cssSelector("div.blocks-container a[href*='/294245/']"));
        appleLink.click();

        getWait().until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("div.list-item__info"), 10));

        List <WebElement> itemsApple = getDriver().findElements(By.cssSelector("div.list-item__info"));

        String firstItemText = itemsApple.get(0).getText();
        Assert.assertTrue(firstItemText.contains("Apple"), "The first card does not have the word Apple");


    }

}
