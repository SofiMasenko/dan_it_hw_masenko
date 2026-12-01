package aqa_hw5.FluentW;

import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class TestMarvelText {
    public static void main(String[] args) {

        String expectedString = "Lego Marvel";

        WebDriver driver = new ChromeDriver();
        driver.get("https://hotline.ua/");
        driver.manage().window().maximize();

        FluentWait <WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(1));

        WebElement linkLego = driver.findElement(By.cssSelector("div.categories-section__inner [href='/ua/constructors-lego/']"));
        linkLego.click();

        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.navigation-block [id='themes-lego']")));

        WebElement themesLink = driver.findElement(By.cssSelector("div.navigation-block [href='/ua/constructors-lego/themes-lego/']"));
        themesLink.click();

        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.items-container")));

        WebElement marvelLink = driver.findElement(By.cssSelector("div.items-container [href='/ua/deti/detskie-konstruktory/670992/']"));
        marvelLink.click();

        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.catalog-title__main")));

        WebElement titleText = driver.findElement(By.cssSelector("h1.catalog-title__main"));

        Assert.assertEquals("This element does not contain the expected text.", expectedString, titleText.getText());

        driver.quit();

    }
}
