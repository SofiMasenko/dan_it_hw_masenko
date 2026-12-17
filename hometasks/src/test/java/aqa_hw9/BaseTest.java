package aqa_hw9;

import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    @BeforeMethod
   public void openSite () {
        open("https://hotline.ua/");
    }
}
