package Pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ProjectTestPage {
    private final SelenideElement openTasksText = $x("//span[@class='subnavigator-title']");
    private final SelenideElement tasksCounter = $x("//div[@class='showing']");
    private final SelenideElement quickTaskButton = $x("//div[@class='inline-issue-create-container']//button[@class='aui-button aui-button-subtle']").as("Quick task button");
    private final SelenideElement setQuickTaskName = $x("//textarea[@class='iic-widget__summary focus-visible']").as("Quick task name");
    private final SelenideElement refreshButton = $x("//a[@class='aui-button aui-button-subtle refresh-table']").as("Refresh button");

    public void checkOpenTaskTitleIsVisible() {
        openTasksText.shouldBe(visible);
    }

    public String getTextFromOpenTasksText() {
        return openTasksText.getText();
    }

    public int parseCounter() {
        tasksCounter.shouldBe(visible, Duration.ofSeconds(3));
        String counter = tasksCounter.getText();
        String[] parts = counter.split("из");
        String numberOfTasksStr = parts[1].trim();
        return Integer.parseInt(numberOfTasksStr);
    }

    public void quickTaskCreate() {
        quickTaskButton.click();
        setQuickTaskName.shouldBe(visible, Duration.ofSeconds(3)).sendKeys("Test");
        setQuickTaskName.sendKeys(Keys.ENTER);
    }

    public void clickOnRefreshButton() {
        refreshButton.click();
    }


}
