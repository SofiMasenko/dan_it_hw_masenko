package aqa_hw8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    public WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;
    }


    public void enterSearchText (String textToSearch){
        WebElement searchField = driver.findElement(By.cssSelector("[type='text']"));
        searchField.sendKeys(textToSearch);
    }

    public void clickOnSearchButton (){
        WebElement searchButton = driver.findElement(By.cssSelector("[title='Поиск']"));
        searchButton.click();
    }

    public void clickOnMainMenuButton (){
        WebElement mainMenuButton = driver.findElement(By.cssSelector("div.button-menu-main "));
        mainMenuButton.click();
    }

    public void clickOnUserInfoButton (){
        WebElement userInfoButton = driver.findElement(By.cssSelector("div.user-info"));
        userInfoButton.click();
    }



}
