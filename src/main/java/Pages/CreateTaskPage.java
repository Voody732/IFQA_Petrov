package Pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class CreateTaskPage {
    private final SelenideElement createTaskWindowName = $x("//h2[text()='Создание задачи']");
    private final SelenideElement projectNameField = $x("//input[@id='project-field']").as("Project name field");
    private final SelenideElement typeOfTaskField = $x("//input[@id='issuetype-field']").as("Type of task");
    private final SelenideElement bugButton = $x("//li[contains(@id, 'ошибка')]/a[@class='aui-list-item-link aui-iconised-link']").as("Bug type");
    private final SelenideElement taskTheme = $x("//input[@class='text long-field']").as("taskName");
    private final SelenideElement taskDescription = $x("//div[@id='description-wiki-edit']//iframe").as("Task description");
    private final SelenideElement taskVisualTypeOfDescription = $x("//div[@id='description-wiki-edit']//button[text()='Визуальный']").as("Visual type");
    private final SelenideElement taskFixInVersion = $x("//select[@id='fixVersions']//option[@value='10001']").as("FixIn versions");
    private final SelenideElement taskPriority = $x("//div[@id='priority-single-select']//input[@id='priority-field']").as("Priority");
    private final SelenideElement taskTag = $x("//textarea[@id='labels-textarea']").as("Tag");
    private final SelenideElement taskEnvironment = $x("//div[@id='environment-wiki-edit']//iframe");
    private final SelenideElement taskVisualTypeOfEnvironment = $x("//div[@id='environment-wiki-edit']//button[text()='Визуальный']").as("Environment type");
    private final SelenideElement taskAffectedVersions = $x("//select[@id='versions']//option[@value='10001']").as("Affected versions");
    private final SelenideElement taskLinkedTasks = $x("//select[@id='issuelinks-linktype']").as("linked tasks");
    private final SelenideElement getTaskLinkedTaskSet = $x("//select[@id='issuelinks-linktype']//option[text()='is cloned by']");
    private final SelenideElement linkedTask = $x("//textarea[@id='issuelinks-issues-textarea']");
    private final SelenideElement taskExecutor = $x("//button[@id='assign-to-me-trigger']").as("Task executor");
    private final SelenideElement taskEpic = $x("//div[@id='customfield_10100-single-select']/input[@id='customfield_10100-field']").as("Epic");
    private final SelenideElement taskTestEpic = $x("//li[a/span[contains(text(),'TEST-205870')]]").as("Chosen Epic");
    private final SelenideElement taskSprint = $x("//div[@id='customfield_10104-single-select']/input[@id='customfield_10104-field']").as("Task sprint");
    private final SelenideElement taskTestSprint = $x("//li[a/span[contains(text(), 'Активный спринт в Доска TEST')]]").as("Chosen sprint");
    private final SelenideElement taskSeriousness = $x("//select[@class='select cf-select']").as("Seriousness");
    private final SelenideElement taskTestSeriousness = $x("//select[@class='select cf-select']/option[@value='10102']").as("Chosen Seriousness");
    private final SelenideElement createTaskButton = $x("//input[@id='create-issue-submit']").as("Create button");
    private final SelenideElement taskLink = $x("//div[@id='aui-flag-container']//a[@class='issue-created-key issue-link']").as("Task link");


    public void checkCreateTaskWindowNameIsVisible() {
        createTaskWindowName.shouldBe(visible, Duration.ofSeconds(5));
    }

    public String getTextFromCreateTaskWindow() {
        return createTaskWindowName.getText();
    }

    public void createTask() {
        projectNameField.click();
        projectNameField.sendKeys(Keys.BACK_SPACE);
        projectNameField.click();
        projectNameField.sendKeys("Test (TEST)");
        projectNameField.unfocus();
        System.out.println(projectNameField.getText());
        typeOfTaskField.click();
        typeOfTaskField.sendKeys(Keys.BACK_SPACE);
        typeOfTaskField.sendKeys("Ошибка");
        bugButton.shouldBe(visible, Duration.ofSeconds(3)).click();
        taskTheme.setValue("BUG-1234");
        checkVisualTypeIsTrue(taskVisualTypeOfDescription, taskDescription);
        setTextToIFrame(taskDescription, "text");
        taskFixInVersion.click();
        taskPriority.click();
        taskPriority.sendKeys("Highest");
        taskPriority.unfocus();
        taskTag.sendKeys("Ratata");
        taskTag.unfocus();
        checkVisualTypeIsTrue(taskVisualTypeOfEnvironment, taskEnvironment);
        setTextToIFrame(taskEnvironment, "Окружение");
        Selenide.executeJavaScript("arguments[0].scrollIntoView(true);", taskAffectedVersions);
        taskAffectedVersions.click();
        taskLinkedTasks.click();
        getTaskLinkedTaskSet.click();
        taskLinkedTasks.unfocus();
        linkedTask.click();
        linkedTask.setValue("TEST-121544");
        linkedTask.sendKeys(Keys.TAB);
        taskExecutor.click();
        taskEpic.click();
        taskEpic.sendKeys("Epic");
        taskTestEpic.shouldBe(visible, Duration.ofSeconds(3)).click();
        taskSprint.click();
        taskTestSprint.shouldBe(visible, Duration.ofSeconds(3)).click();
        taskSeriousness.shouldBe(visible, Duration.ofSeconds(3)).click();
        taskTestSeriousness.shouldBe(visible, Duration.ofSeconds(3)).click();
        taskSeriousness.unfocus();
        createTaskButton.click();
    }

    public void checkVisualTypeIsTrue(SelenideElement visualButton, SelenideElement scrollToElement) {
        Selenide.executeJavaScript("arguments[0].scrollIntoView(true);", visualButton);
        String ariaValue = visualButton.getAttribute("aria-pressed");
        boolean isPressed = "true".equals(ariaValue);
        if (!isPressed) {
            visualButton.click();
        } else Selenide.executeJavaScript("arguments[0].scrollIntoView(true);", scrollToElement);
    }

    public void setTextToIFrame(SelenideElement iFrame, String text) {
        switchTo().frame(iFrame);
        SelenideElement body = $("body");
        body.shouldBe(visible, enabled);
        body.clear();
        body.setValue(text);
        switchTo().defaultContent();
    }

    public List<String> expectedTextFromTaskFields() {
        return new ArrayList<>(Arrays.asList("Test",
                "Ошибка", "BUG-1234", "text", "Version 2.0", "Highest", "Ratata", "Окружение",
                "Version 2.0", "is cloned by", "TEST-121544", "AT3", "Epic", "Доска Спринт 1", "S2 Значительный/Major"));
    }

    public void goToCreatedTask() {
        taskLink.click();
    }
//    public void setProjectName() {
//        projectNameField.click();
//        projectNameField.sendKeys(Keys.BACK_SPACE);
//        projectNameField.click();
//        projectNameField.sendKeys("Test (TEST)");
//        projectNameField.unfocus();
//    }

//    public void setTypeOfTask() {
//        typeOfTaskField.click();
//        typeOfTaskField.sendKeys(Keys.BACK_SPACE);
//        typeOfTaskField.sendKeys("Ошибка");
//        bugButton.shouldBe(visible, Duration.ofSeconds(3)).click();
//    }

//    public void setTaskTheme() {
//        taskTheme.setValue("BUG-1234");
//    }


//    public void checkTaskVisualTypeOfDescriptionIsActive() {
//        checkVisualTypeIsTrue(taskVisualTypeOfDescription, taskDescription);
//    }

//    public void setTaskDescription() {
//        setTextToIFrame(taskDescription, "text");
//    }

//    public void setTaskFixInVersion() {
//        taskFixInVersion.click();
//    }

//    public void setTaskPriority() {
//        taskPriority.click();
//        taskPriority.sendKeys("Highest");
//        taskPriority.unfocus();
//    }

//    public void setTaskTag() {
//        taskTag.sendKeys("Ratata");
//        taskTag.unfocus();
//    }

//    public void checkTaskVisualTypeOfEnvironment() {
//        checkVisualTypeIsTrue(taskVisualTypeOfEnvironment, taskEnvironment);
//    }


//    public void setTaskEnvironment() {
//        setTextToIFrame(taskEnvironment, "Окружение");
//    }

//    public void setTaskAffectedVersions() {
//        Selenide.executeJavaScript("arguments[0].scrollIntoView(true);", taskAffectedVersions);
//        taskAffectedVersions.click();
//    }

//    public void setLinkedTaskStatus() {
//        taskLinkedTasks.click();
//        getTaskLinkedTaskSet.click();
//        taskLinkedTasks.unfocus();
//    }

//    public void setLinkedTask() {
//        linkedTask.click();
//        linkedTask.setValue("TEST-121544");
//        linkedTask.sendKeys(Keys.TAB);
//    }

//    public void setTaskExecutor() {
//        taskExecutor.click();
//    }

    //  public void setTaskEpic() {
//        taskEpic.click();
//        taskEpic.sendKeys("Epic");
//        taskTestEpic.shouldBe(visible, Duration.ofSeconds(3)).click();
    //    public void setTaskSprint() {
//        taskSprint.click();
//        taskTestSprint.shouldBe(visible, Duration.ofSeconds(3)).click();
//    }

    //    public void setTaskSeriousness() {
//        taskSeriousness.shouldBe(visible, Duration.ofSeconds(3)).click();
//        taskTestSeriousness.shouldBe(visible, Duration.ofSeconds(3)).click();
//        taskSeriousness.unfocus();
//    }
//
//    public void clickOnCreateButton() {
//        createTaskButton.click();
//    }
//

}



