package aqa_hw10.Pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class CartPage {

    private SelenideElement productNameAddedToCart = $("a[class*='text-[12px]/4 xl:text-[14px]/5']");
    private SelenideElement cleanCartButton = $(byText("Очистити кошик"));
    private SelenideElement confirmPopupWindow = $("[class*='w-[calc(100%-24px)] max-w-[400px]']");

    @Step ("User get product name on the Cart page")
    public String getProductNameInCart () {
        return productNameAddedToCart
            .shouldBe(visible)
            .getText();
    }

    @Step ("User clean cart by the click on the clean cart button")
    public void clickOnCleanCartButton() {
        cleanCartButton.shouldBe(visible).click();
    }

    @Step("Verify the display of the confirmation window")
    public boolean isConfirmPopupDisplayed(){
        return confirmPopupWindow.shouldBe(visible).isDisplayed();
    }

}

