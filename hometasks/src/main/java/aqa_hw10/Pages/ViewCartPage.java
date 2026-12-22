package aqa_hw10.Pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ViewCartPage {
    private SelenideElement goToCartPageButton = $("[aria-label='Кошик']");

    @Step ("The user navigates to the cart page by the click on Cart Page Button on the View CartPage")
    public void clickOnGoToCartPageButton () {
        goToCartPageButton.shouldBe(visible).click();
    }
}
