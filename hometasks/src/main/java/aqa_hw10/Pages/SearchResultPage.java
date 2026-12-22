package aqa_hw10.Pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SearchResultPage {
    private ElementsCollection productCards = $$("[data-testid='product-card']");
    private String productNameSelector = "[class*='transition-underline']";
    private String productImageSelector = "img[class*='block w-31 h-31']";

    @Step("User get product card from the list by the {product index} on the Search Result Page")
    private SelenideElement getProductElement (int productIndex){
       return productCards.shouldHave(sizeGreaterThanOrEqual(productIndex)).get(productIndex -1);
    }

    @Step ("User get product name from the product card by the {product index} on the Search Result page")
    public String getProductName (int productIndex) {
        SelenideElement product = getProductElement(productIndex);
        return product.$(productNameSelector).getText();
    }

    @Step("User click on product link button on the product card by the {product index} on the Search Result page")
    public void clickOnProductLinkButton (int productIndex) {
        SelenideElement product = getProductElement(productIndex);
        product.$(productImageSelector).click();
    }

}
