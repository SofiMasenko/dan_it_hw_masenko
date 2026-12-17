package aqa_hw9;

import org.openqa.selenium.By;


import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SubcategoryDetailsPage {

    private static final By SUBCATEGORY_TITLE = By.cssSelector("h1.catalog-title__main");

    public String getSubcategoryPageTitleName (){
        return $(SUBCATEGORY_TITLE).shouldBe(visible, Duration.ofSeconds(10)).getText();
    }
}
