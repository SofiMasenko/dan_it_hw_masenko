package lecture_examples;

import com.codeborne.selenide.collections.SizeGreaterThanOrEqual;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;


public class ComparePage {

    public String getCompareProductName (int productIndex){
        return $$("[class='compare-table-product-card__title']")
                .filter(visible)
                .shouldHave(sizeGreaterThanOrEqual(2), Duration.ofSeconds(10))
                .get(productIndex - 1)
                .getText();
    }
}
