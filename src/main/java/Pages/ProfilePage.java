package Pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ProfilePage {
    private final SelenideElement myTaskListTitle = $x("//h3[text()='Назначенные мне']").as("Заголовок списка задач");
    private final SelenideElement projectsButton = $x("//a[@title='Просмотр недавних проектов или списка всех проектов']").as("Кнопка Проекты");
    private final SelenideElement projectsListName = $x("//div[@id='project_current']/descendant::strong[text()='Текущие проекты']");
    private final SelenideElement testProject = $x("//li[@id='admin_main_proj_link']");
    private final SelenideElement quickSearch = $x("//input[@id='quickSearchInput']");
    private final SelenideElement testSeleniumATHomework = $x("//li[@original-title='TestSeleniumATHomework']");
    private final SelenideElement createButton = $x("//a[@id='create_link']");
    private final SelenideElement tasksButton = $x("//a[@title='Поиск и просмотр недавних задач']").as("Tasks button");
    private final SelenideElement taskSearch = $x("//li[@id='issues_new_search_link']").as("Task search");
    private final SelenideElement findName = $x("//h1[@title='Искать']").as("Find name");

    public void checkMyTaskListTitleIsVisible() {
        myTaskListTitle.shouldBe(visible, Duration.ofSeconds(3));
    }

    public String getNameFromMyTaskListTitle() {
        return myTaskListTitle.getText();
    }

    public void clickOnProjectsButton() {
        projectsButton.click();
    }

    public String getNameFromProjectsList() {
        return projectsListName.getText();
    }

    public void goToTestProject() {
        testProject.click();
    }


    public void gotoTestSeleniumATHomework() {
        quickSearch.sendKeys("TestSeleniumATHomework");
        testSeleniumATHomework.click();
    }

    public void clickOnCreateButton() {
        createButton.click();
    }

    public void clickOnTasksButton() {
        tasksButton.click();
    }

    public void clickOnTaskSearch() {
        taskSearch.shouldBe(visible, Duration.ofSeconds(3)).click();
    }

    public String getTextAfterClickOnTaskSearch() {
        return taskSearch.getText();
    }

    public String getFindNameText() {
        return findName.getText();
    }
}
