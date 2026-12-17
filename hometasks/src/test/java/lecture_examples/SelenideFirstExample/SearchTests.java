package lecture_examples.SelenideFirstExample;


import com.codeborne.selenide.Selenide;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SearchTests {

    @Test
    public void VerifySearchWorksCorrectly (){

        String wordToFind = "iPhone";

        Selenide.open("https://hotline.ua/");
        $("[type='text']").setValue("iPhone");
        $("[class='search__btn flex middle-xs center-xs']").click();

        String actualTitleText = $("div.search__title").shouldBe(visible).getText();

        Assert.assertTrue(actualTitleText.contains(wordToFind));



    }

}
