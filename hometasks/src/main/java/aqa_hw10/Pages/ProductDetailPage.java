package aqa_hw10.Pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ProductDetailPage {

    private SelenideElement productTitleOnProductPage = $("h1[class*='text-[20px]']");
    private SelenideElement addProductToCartButton = $(byText("Купити"));
    private SelenideElement viewCartButton = $("div.header-basket");

    @Step ("User get title text on the Product Detail Page")
    public String getProductPageTitle() {
        return productTitleOnProductPage
                .shouldBe(visible)
                .getText();
    }

    @Step("User add product to cart by the click on Add Product to Cart Button on the Product Detail Page")
    public void addProductToCart () {
        addProductToCartButton.shouldBe(visible).click();
    }

    @Step ("User can see the contents of the cart by the click on Curt Button on the Product Detail Page ")
    public void clickOnViewCartPageButton() {
        viewCartButton.shouldBe(visible).click();
    }
}
