package aqa_hw8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SubcategoryDetailsPage {

    private WebDriver driver;
    private WebDriverWait driverWait;
    private static final By SUBCATEGORY_TITLE = By.cssSelector("h1.catalog-title__main");


    public SubcategoryDetailsPage(WebDriver driver) {
        this.driver = driver;
        driverWait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getSubcategoryPageTitleName (){
        driverWait.until(ExpectedConditions.visibilityOfElementLocated(SUBCATEGORY_TITLE));
        WebElement titleSubcategory = driver.findElement(SUBCATEGORY_TITLE);
        return titleSubcategory.getText();
    }
}
