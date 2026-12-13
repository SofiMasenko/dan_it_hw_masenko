package aqa_hw8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogMainMenuPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final By CATEGORY_ELEMENTS = By.cssSelector("li.menu-main__item");
    private static final By CATEGORY_LINK = By.cssSelector("[class='menu-main__item-link']");

    public CatalogMainMenuPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private WebElement getCategoryLinkButton (int categoryIndex){
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(CATEGORY_ELEMENTS, 23));
        List <WebElement> CategoryButton = driver.findElements(CATEGORY_ELEMENTS);
        return CategoryButton.get(categoryIndex - 1);
    }

    public String getCategoryName (int categoryIndex){
        WebElement category = getCategoryLinkButton(categoryIndex);
        WebElement categoryName = category.findElement(CATEGORY_LINK);
        return categoryName.getText();
    }

    public void clickOnCategory(int categoryIndex){
        WebElement category = getCategoryLinkButton(categoryIndex);
        WebElement categoryLink = category.findElement(CATEGORY_LINK);
        categoryLink.click();
    }


}
