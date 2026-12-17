package lecture_examples.Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionsExamples {

    @Test

    public void actionPractice(){
        WebDriver driver = new ChromeDriver();
        WebElement element = driver.findElement(By.cssSelector(""));
        WebElement sourse = driver.findElement(By.cssSelector(""));
        WebElement target = driver.findElement(By.cssSelector(""));

        Actions actions = new Actions(driver);

        actions.moveToElement(element).perform();

        actions.doubleClick().perform();

        actions.contextClick().perform();

        actions.dragAndDrop(sourse,target).perform();

    }
}
