package aqa_hw5.ImplicitW;

import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static java.lang.Thread.sleep;

public class TestMenuWithBtn {
    public static void main(String[] args)  {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
        driver.get("https://hotline.ua/");
        driver.manage().window().maximize();

        WebElement categoriesSecComp = driver.findElement(By.cssSelector("a.categories-section__link[href='/ua/computer/']"));
        categoriesSecComp.click();

        WebElement leptopButton = driver.findElement(By.cssSelector("img[alt='фото Ноутбуки']"));
        leptopButton.click();

        WebElement macBookAirBtn = driver.findElement(By.cssSelector(".list-body img[src='/img/tx/563/563137632_s265.jpg']"));
        macBookAirBtn.click();

        WebElement buttonBlockMenu = driver.findElement(By.cssSelector("[class='zoom-gallery__sidebar']"));

        Assert.assertTrue(buttonBlockMenu.isDisplayed());

        driver.quit();
    }
}
