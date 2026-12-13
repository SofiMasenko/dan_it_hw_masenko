package aqa_hw8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CategoryDetailsPage {

    private WebDriver driver;
    private WebDriverWait waiter;
    private static final By CATEGORY_PAGE_TITLE = By.cssSelector("h1.title-page");
    private static final By SUBCATEGORY_CARD = By.cssSelector("a.section-navigation__link");
    private static final By SUBCATEGORY_TITLE_TEXT = By.cssSelector("div.section-navigation__link-text");


    public CategoryDetailsPage(WebDriver driver) {
        this.driver = driver;
        waiter = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getCategoryPageTitle (){
        waiter.until(ExpectedConditions.visibilityOfElementLocated(CATEGORY_PAGE_TITLE));
        WebElement titleCategory = driver.findElement(CATEGORY_PAGE_TITLE);
        return titleCategory.getText();
    }

    private WebElement getSubcategoryCard (int subcategoryIndex) {
        waiter.until(ExpectedConditions.numberOfElementsToBeMoreThan(SUBCATEGORY_CARD, 50));
        List <WebElement> subcategoryCards = driver.findElements(SUBCATEGORY_CARD);
        return subcategoryCards.get(subcategoryIndex - 1);
    }

    public String getSubcategoryLinkButtonName (int subcategoryIndex) {
        WebElement card = getSubcategoryCard(subcategoryIndex);
        WebElement subcategoryCardName = card.findElement(SUBCATEGORY_TITLE_TEXT);
        return subcategoryCardName.getText();
    }

   public void clickOnSubcategory (int subcategoryIndex) {
       WebElement card = getSubcategoryCard(subcategoryIndex);
       WebElement subcategoryCardName = card.findElement(SUBCATEGORY_TITLE_TEXT);
       subcategoryCardName.click();
    }
}
