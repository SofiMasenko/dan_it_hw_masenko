package lecture_examples;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.collections.SizeGreaterThan;
import com.codeborne.selenide.collections.SizeGreaterThanOrEqual;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SearchResultPage {

    public String getProductName (int productIndex) {
        ElementsCollection productElements  = $$ ("div.list-item").shouldHave(sizeGreaterThanOrEqual(48), Duration.ofSeconds(10) );
        SelenideElement product = productElements.get(productIndex -1).$("[class='list-item__title-container m_b-5']");
        return product.getText();
    }

    public void clickOnProductCompareButton (int productIndex) {
        ElementsCollection productElements  = $$ ("div.list-item").shouldHave(sizeGreaterThanOrEqual(48));
        SelenideElement product = productElements.get(productIndex -1);
        product.$("div.compare-button-wrapper").click();
    }
}
