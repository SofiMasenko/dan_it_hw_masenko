package aqa_hw10.Tests;

import com.codeborne.selenide.Selenide;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    @BeforeMethod
    public void openSite (){
        Selenide.open("https://pethouse.ua/ua/");

}

@AfterMethod(alwaysRun = true)
public void tearDown() {
    Selenide.clearBrowserCookies();
    Selenide.clearBrowserLocalStorage();
}
}