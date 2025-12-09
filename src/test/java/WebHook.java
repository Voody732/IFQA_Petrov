import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebHook {
    @BeforeAll
    public static void loadConfig() {
        CustomProperties.loadProperties();
        Configuration.browser = "chrome";
        Configuration.browserCapabilities = new ChromeOptions().addArguments("--kiosk", "--disable-application-cache");
    }

    @BeforeEach
    public void initBrowser() {
        Selenide.open(CustomProperties.getProps().getProperty("main.url"));
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
