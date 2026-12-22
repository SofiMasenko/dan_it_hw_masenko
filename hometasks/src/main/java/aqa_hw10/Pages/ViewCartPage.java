package aqa_hw10.Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ViewCurtPage {
    private SelenideElement goToCartPageButton = $("[aria-label='Кошик']");

    public void clickOnGoToCartPageButton () {
        goToCartPageButton.shouldBe(visible).click();
    }
}
