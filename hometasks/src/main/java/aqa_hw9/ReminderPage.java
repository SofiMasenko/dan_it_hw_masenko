package aqa_hw9;



import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ReminderPage {


    public String getReminderTitle() {
        $("[class='content reminder-form']").shouldBe(visible, Duration.ofSeconds(10));
        return $("[class='h3 m_b-15']").shouldBe(visible, Duration.ofSeconds(10)).getText();
    }

    public boolean contactInputIsDisplayed() {
        return $("[type='text']").is(visible,Duration.ofSeconds(10));
    }

}