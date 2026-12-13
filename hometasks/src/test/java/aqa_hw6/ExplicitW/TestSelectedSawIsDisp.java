package aqa_hw6.ExplicitW;

import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestSelectedSawIsDisp {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://hotline.ua/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement mainMenuButton = driver.findElement(By.cssSelector("div.button-menu-main "));
        mainMenuButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul.menu-main__list")));

        WebElement dachaSadButton = driver.findElement(By.cssSelector("ul.menu-main__list [data-id='1437']"));
        dachaSadButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.blocks-container")));

        WebElement sawButton = driver.findElement(By.cssSelector("div.blocks-container [href='/ua/dacha_sad/cepnye-pily/']"));
        sawButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.catalog-list")));

        WebElement firstSaw = driver.findElement(By.cssSelector("img[src='/img/tx/417/417892497_s265.jpg']"));
        firstSaw.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.zoom-gallery__sidebar")));

        WebElement heartButton = driver.findElement(By.cssSelector("div.zoom-gallery__box-content [title='Додати товар в особисті списки']"));
        heartButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href='/ua/profile/guest/lists/bookmarks/']")));

        WebElement linkButton = driver.findElement(By.cssSelector("a[href='/ua/profile/guest/lists/bookmarks/']"));
        linkButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.m_b-30")));

        WebElement selectedSaw = driver.findElement(By.cssSelector("div.m_b-30"));

        Assert.assertTrue(selectedSaw.isDisplayed());

        driver.quit();
    }
}
