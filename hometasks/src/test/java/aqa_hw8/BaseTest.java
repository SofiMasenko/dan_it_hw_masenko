package aqa_hw8;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    private WebDriver driver;


    @BeforeMethod
    public void initDriver (){
        driver = new ChromeDriver();
        driver.get("https://hotline.ua/");
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void quitDriver (){
        driver.quit();
    }

    public WebDriver getDriver() {
        return driver;
    }
}
