package aqa_hw10.Pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class HomePage {
    private SelenideElement searchField = $("[data-testid='search-input-desktop']");
    private SelenideElement searchButton = $(byText("Знайти"));

    @Step("User enter {textToSearch} into the search field on the Home Page")
    public void enterTextToSearchField(String textToSearch) {
        searchField.setValue(textToSearch);
    }

    @Step("User click on search button on the Home Page")
    public void clickOnSearchButton() {
        searchButton.click();
    }
}
