package aqa_hw6.ExplicitW;

import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TestMenuWish {
    public static void main(String[] args) {

        int firstStuffIndex = 0;

        WebDriver driver = new ChromeDriver();
        driver.get("https://hotline.ua/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement searchTrem = driver.findElement(By.cssSelector("input[type='text']"));
        searchTrem.sendKeys("Trixie");

        WebElement searchButton = driver.findElement(By.cssSelector("[title='Поиск']"));
        searchButton.click();

        wait.until(ExpectedConditions.numberOfElementsToBe(By.cssSelector("div.list-item"), 48));

        List <WebElement> someStuff = driver.findElements(By.cssSelector("div.list-item"));

        WebElement stuffElement = someStuff.get(firstStuffIndex);

        WebElement savedNameOfFirstStuff = stuffElement.findElement(By.cssSelector("div.list-item__info [href*='/trixie-kondiconer-dlya-sobak-z-maslom-zhozhoba-250-ml-29193/']"));
        String savedNameFirstStuffAsString = savedNameOfFirstStuff.getText();

        savedNameOfFirstStuff.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='main-block content']")));

        WebElement selectedButton = driver.findElement(By.cssSelector("div.container div[title='Додати товар в особисті списки']"));
        selectedButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(" a[href='/ua/profile/guest/lists/bookmarks/']")));

        WebElement arrowButton = driver.findElement(By.cssSelector(" a[href='/ua/profile/guest/lists/bookmarks/']"));
        arrowButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='product-list-item__actions']")));

        WebElement nameSelectedStuff = driver.findElement(By.cssSelector("[class='product-list-item__content']"));
        Assert.assertTrue(nameSelectedStuff.getText().contains(savedNameFirstStuffAsString));

        driver.quit();
    }
}
