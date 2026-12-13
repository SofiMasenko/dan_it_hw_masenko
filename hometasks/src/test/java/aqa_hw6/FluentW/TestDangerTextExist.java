package aqa_hw6.FluentW;

import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class TestDangerTextExist {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://hotline.ua/");
        driver.manage().window().maximize();

        FluentWait <WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(1));

        WebElement adultSectionButton = driver.findElement(By.cssSelector("div.categories-section__inner [href='/ua/adult/']"));
        adultSectionButton.click();

        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.blocks-container")));

        WebElement vibrLinkButton = driver.findElement(By.cssSelector("div.blocks-container [href='/ua/adult/vibratory/']"));
        vibrLinkButton.click();

        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.modal__title")));

        WebElement dangerText = driver.findElement(By.cssSelector("div.modal__title"));

        Assert.assertTrue(dangerText.isDisplayed());

        driver.quit();

    }
}
