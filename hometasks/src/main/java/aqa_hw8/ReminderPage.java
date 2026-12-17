package aqa_hw8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReminderPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ReminderPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getReminderTitle (){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class='content reminder-form']")));
        WebElement reminderTitle = driver.findElement(By.cssSelector("[class='h3 m_b-15']"));
        return reminderTitle.getText();
    }

    public boolean contactInputIsDisplayed (){
        WebElement contactInputField = driver.findElement(By.cssSelector("[type='text']"));
        return contactInputField.isDisplayed();
    }

}
