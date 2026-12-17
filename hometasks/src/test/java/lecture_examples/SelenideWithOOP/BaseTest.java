package lecture_examples.SelenideWithOOP;

import com.codeborne.selenide.Selenide;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    @BeforeMethod
    public void openSite (){
        open("https://hotline.ua/");
    }



}
