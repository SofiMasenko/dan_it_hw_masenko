package aqa_hw9;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import java.time.Duration;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Selenide.$$;

public class CatalogMainMenuPage {

    private static final By CATEGORY_ELEMENTS = By.cssSelector("li.menu-main__item");
    private static final By CATEGORY_LINK = By.cssSelector("[class='menu-main__item-link']");


    private SelenideElement getCategoryLinkButton(int categoryIndex) {
        ElementsCollection categoryLink = $$(CATEGORY_ELEMENTS)
                .shouldHave(sizeGreaterThanOrEqual(23), Duration.ofSeconds(10));
        return categoryLink.get(categoryIndex - 1);
    }

    public String getCategoryName(int categoryIndex) {
        return getCategoryLinkButton(categoryIndex)
                .$(CATEGORY_LINK)
                .getText();
    }

    public void clickOnCategory(int categoryIndex) {
        getCategoryLinkButton(categoryIndex)
                .$(CATEGORY_LINK)
                .click();
    }
}
