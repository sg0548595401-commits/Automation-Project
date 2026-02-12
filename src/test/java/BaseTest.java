import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setup() {
        // אתחול הדרייבר באמצעות WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // הגדרת המתנה (Implicit Wait) ומקסום מסך
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // כניסה לאתר
        driver.get("https://www.btl.gov.il/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}