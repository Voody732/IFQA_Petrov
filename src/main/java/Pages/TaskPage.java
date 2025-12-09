package Pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class TaskPage {
    private final SelenideElement taskName = $x("//h1[@class='editable-field inactive']");
    private final SelenideElement taskStatusField = $x("//span[@id='status-val']");
    private final SelenideElement taskFixInField = $x("//a[contains(@href, '/issues/?jql=project')]");
    private final SelenideElement taskNumber = $x("//a[@id='key-val']").as("Task number");
    private final SelenideElement onWorkStatus = $x("//span[text()='В работе']").as("On work status");
    private final SelenideElement hasRefreshed = $x("//div[contains(text(), 'был обновлен')]").as("Has refreshed");
    private final SelenideElement closeMessageHasRefreshButton = $x("//button[@class='aui-close-button']").as("Close message");
    private final SelenideElement businessProcessButton = $x("//span[contains(text(),'Бизнес-процесс')]").as("Business process");
    private final SelenideElement doneStatus = $x("//span[contains(text(), 'Выполнено')]").as("Done");
    private final SelenideElement projectName = $x("//a[@id='project-name-val']").as("Project name");
    private final SelenideElement type = $x("//span[@id='type-val']");
    private final SelenideElement description = $x("//div[@id='description-val']//p");
    private final SelenideElement fixInVersion = $x("//span[@id='fixVersions-field']");
    private final SelenideElement priority = $x("//span[@id='priority-val']");
    private final SelenideElement tag = $x("//a[@class='lozenge']/span");
    private final SelenideElement environment = $x("//div[@id='environment-val']//p");
    private final SelenideElement touchedVersion = $x("//span[@id='versions-field']");
    private final SelenideElement typeOfLink = $x("//dt[@title='is cloned by']");
    private final SelenideElement linkedTask = $x("//a[@class='issue-link link-title']");
    private final SelenideElement executor = $x("//span[@id='assignee-val']//span[@class='user-hover']");
    private final SelenideElement epic = $x("//a[@class='aui-label ghx-label-13']");
    private final SelenideElement sprint = $x("//div[@id='customfield_10104-val']");
    private final SelenideElement seriousness = $x("//div[@id='customfield_10400-val']");
    private final SelenideElement taskLink = $x("//div[@id='aui-flag-container']//a[@class='issue-created-key issue-link']").as("Task link");

//    public void checkTaskNameIsVisible() {
//        taskName.shouldBe(visible, Duration.ofSeconds(3));
//    }

    public String getTextFromTaskName() {

        return taskName.shouldBe(visible, Duration.ofSeconds(3)).getText();
    }

    public String getStatus() {
        return taskStatusField.shouldBe(visible, Duration.ofSeconds(3)).getText();
    }

    public void setStatus(SelenideElement statusButton) {
        statusButton.click();
        taskLink.shouldBe(disappear);

    }

    public String getTextFixInField() {
        return taskFixInField.getText();
    }

    public String getTaskNumber() {
        return taskNumber.getText();
    }

    public void setOnWorkStatus() {
        setStatus(onWorkStatus);
    }

    public String getTextFromHasRefreshedMessage() {
        String textFromMessage = hasRefreshed.shouldBe(visible, Duration.ofSeconds(3)).getText();
        closeMessageHasRefreshButton.click();
        return textFromMessage;
    }

    public void setDoneStatus() {
        businessProcessButton.click();
        setStatus(doneStatus);
    }

    public List<String> actualTextFromTaskFields() {
        List<String> textFromTaskFields = new ArrayList<>();
        textFromTaskFields.add(projectName.getText());
        textFromTaskFields.add(type.getText());
        textFromTaskFields.add(getTextFromTaskName());
        textFromTaskFields.add(description.getText());
        textFromTaskFields.add(fixInVersion.getText());
        textFromTaskFields.add(priority.getText());
        textFromTaskFields.add(tag.getText());
        textFromTaskFields.add(environment.getText());
        textFromTaskFields.add(touchedVersion.getText());
        textFromTaskFields.add(typeOfLink.getText());
        textFromTaskFields.add(linkedTask.getText());
        textFromTaskFields.add(executor.getText());
        textFromTaskFields.add(epic.getText());
        textFromTaskFields.add(sprint.getText());
        textFromTaskFields.add(seriousness.getText());
        return textFromTaskFields;
    }
}
