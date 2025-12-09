import Pages.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.sleep;

public class LoginTest extends WebHook {
    private final LoginPage loginPage = new LoginPage();
    private final ProfilePage profilePage = new ProfilePage();
    private final ProjectTestPage projectTestPage = new ProjectTestPage();
    private final TaskPage taskPage = new TaskPage();
    private final CreateTaskPage createTaskPage = new CreateTaskPage();


    @Test
    @DisplayName("Проверка логина")
    public void loginTest() {
        loginPage.LoginInJira();
        profilePage.checkMyTaskListTitleIsVisible();
        Assertions.assertEquals("Назначенные мне", profilePage.getNameFromMyTaskListTitle(), "Ошибка");
    }

    @Test
    @DisplayName("Проверка перехода в проект Тест")
    public void toTestProjectTest() {
        loginPage.LoginInJira();
        profilePage.checkMyTaskListTitleIsVisible();
        Assertions.assertEquals("Назначенные мне", profilePage.getNameFromMyTaskListTitle(), "Ошибка");
        profilePage.clickOnProjectsButton();
        Assertions.assertEquals("ТЕКУЩИЕ ПРОЕКТЫ", profilePage.getNameFromProjectsList(), "Ошибка");
        profilePage.goToTestProject();
        projectTestPage.checkOpenTaskTitleIsVisible();
        Assertions.assertEquals("Открытые задачи", projectTestPage.getTextFromOpenTasksText(), "Ошибка");
    }

    @Test
    @DisplayName("Проверка работы счётчика")
    public void counterTest() {
        loginPage.LoginInJira();
        profilePage.checkMyTaskListTitleIsVisible();
        Assertions.assertEquals("Назначенные мне", profilePage.getNameFromMyTaskListTitle(), "Ошибка");
        profilePage.clickOnTasksButton();
        Assertions.assertEquals("Поиск задач", profilePage.getTextAfterClickOnTaskSearch(), "Ошибка");
        profilePage.clickOnTaskSearch();
        Assertions.assertEquals("Искать", profilePage.getFindNameText(), "Ошибка");
        int actualCounter = projectTestPage.parseCounter();
        System.out.println(actualCounter);
        profilePage.clickOnProjectsButton();
        Assertions.assertEquals("ТЕКУЩИЕ ПРОЕКТЫ", profilePage.getNameFromProjectsList(), "Ошибка");
        profilePage.goToTestProject();
        projectTestPage.checkOpenTaskTitleIsVisible();
        Assertions.assertEquals("Открытые задачи", projectTestPage.getTextFromOpenTasksText(), "Ошибка");
        projectTestPage.quickTaskCreate();
        sleep(3000);
        Assertions.assertEquals("Test", taskPage.getTextFromTaskName(), "Ошибка");
        int expectedCounter = projectTestPage.parseCounter();
        Assertions.assertEquals(expectedCounter, actualCounter + 1, "Ошибка");
    }

    @Test
    @DisplayName("Проверка TestSeleniumATHomework")
    public void testSeleniumATHomeworkTest() {
        loginPage.LoginInJira();
        profilePage.checkMyTaskListTitleIsVisible();
        Assertions.assertEquals("Назначенные мне", profilePage.getNameFromMyTaskListTitle(), "Ошибка");
        profilePage.gotoTestSeleniumATHomework();
        Assertions.assertEquals("TestSeleniumATHomework", taskPage.getTextFromTaskName(), "Ошибка");
        Assertions.assertEquals("СДЕЛАТЬ", taskPage.getStatus(), "Ошибка");
        Assertions.assertEquals("Version 2.0", taskPage.getTextFixInField(), "Ошибка");
        System.out.println($x("//span[@id='versions-field']").getText());
    }

    @Test
    @DisplayName("Создание таски")
    public void createTaskTest() {
        loginPage.LoginInJira();
        profilePage.checkMyTaskListTitleIsVisible();
        Assertions.assertEquals("Назначенные мне", profilePage.getNameFromMyTaskListTitle(), "Ошибка");
        profilePage.clickOnCreateButton();
        createTaskPage.checkCreateTaskWindowNameIsVisible();
        Assertions.assertEquals("Создание задачи", createTaskPage.getTextFromCreateTaskWindow(), "Ошибка");
        createTaskPage.createTask();
        createTaskPage.goToCreatedTask();
        taskPage.actualTextFromTaskFields();
        List<String> actualField = taskPage.actualTextFromTaskFields();
        List<String> expectedField = createTaskPage.expectedTextFromTaskFields();
        Assertions.assertEquals(expectedField, actualField, "Ошибка");
        String expectedMessage = taskPage.getTaskNumber() + " был обновлен.";
        taskPage.setOnWorkStatus();
        String messageAfterSetOnWork = taskPage.getTextFromHasRefreshedMessage();
        Assertions.assertEquals(expectedMessage, messageAfterSetOnWork, "Ошибка");
        taskPage.setDoneStatus();
        String messageAfterSetDone = taskPage.getTextFromHasRefreshedMessage();
        System.out.println(messageAfterSetDone);
        Assertions.assertEquals(expectedMessage, messageAfterSetDone, "Ошибка");


//        createTaskPage.setTypeOfTask();
//        createTaskPage.setTaskTheme();
//        createTaskPage.checkTaskVisualTypeOfDescriptionIsActive();
//        createTaskPage.setTaskDescription();
//        createTaskPage.setTaskFixInVersion();
//        createTaskPage.setTaskPriority();
//        createTaskPage.setTaskTag();
//        createTaskPage.checkTaskVisualTypeOfEnvironment();
//        createTaskPage.setTaskEnvironment();
//        createTaskPage.setTaskAffectedVersions();
//        createTaskPage.setLinkedTaskStatus();
//        createTaskPage.setLinkedTask();
//        createTaskPage.setTaskExecutor();
//        createTaskPage.setTaskEpic();
//        createTaskPage.setTaskSprint();
//        createTaskPage.setTaskSeriousness();
//        createTaskPage.clickOnCreateButton();
//        createTaskPage.goToCreatedTask();
//        String taskNumber = taskPage.getTaskNumber() + " был обновлен.";
//        System.out.println(taskNumber);
//        taskPage.setOnWorkStatus();
//        String messageAfterSetOnWork = taskPage.getTextFromHasRefreshedMessage();
//        System.out.println(messageAfterSetOnWork);
//        taskPage.setDoneStatus();
//        String messageAfterSetDone = taskPage.getTextFromHasRefreshedMessage();
//        System.out.println(messageAfterSetDone);
    }
}
