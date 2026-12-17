package aqa_hw9;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CategoryDetailsPage {

    private static final By CATEGORY_PAGE_TITLE = By.cssSelector("h1.title-page");
    private static final By SUBCATEGORY_CARD = By.cssSelector("a.section-navigation__link");
    private static final By SUBCATEGORY_TITLE_TEXT = By.cssSelector("div.section-navigation__link-text");


    public String getCategoryPageTitle () {

        return  $(CATEGORY_PAGE_TITLE).shouldBe(visible, Duration.ofSeconds(10)).getText();
    }

    private SelenideElement getSubcategoryCard (int subcategoryIndex) {
              ElementsCollection subcategoryCard = $$(SUBCATEGORY_CARD)
                .shouldHave(sizeGreaterThanOrEqual(23), Duration.ofSeconds(10));
              return subcategoryCard.get(subcategoryIndex -1);

    }

    public String getSubcategoryLinkButtonName(int subcategoryIndex) {
        return getSubcategoryCard(subcategoryIndex)
                .$(SUBCATEGORY_TITLE_TEXT)
                .getText();
    }

    public void clickOnSubcategory(int subcategoryIndex) {
        getSubcategoryCard(subcategoryIndex)
                .$(SUBCATEGORY_TITLE_TEXT)
                .click();
}
}
