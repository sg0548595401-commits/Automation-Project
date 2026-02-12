import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BranchDetailsPage extends BtlBasePage {

    // שימוש בנקודה (.) במקום text() מבטיח שנמצא את הטקסט גם אם הוא בתוך span או b
    @FindBy(xpath = "//*[contains(., 'כתובת')]")
    private WebElement addressInfo;

    @FindBy(xpath = "//*[contains(., 'קבלת קהל')]")
    private WebElement receptionInfo;

    @FindBy(xpath = "//*[contains(., 'מענה טלפוני')]")
    private WebElement phoneInfo;

    public BranchDetailsPage(WebDriver driver) {
        super(driver);
    }

    // פונקציה חכמה שמחכה עד שהאלמנט יופיע (פותר בעיות טעינה)
    private boolean isElementPresent(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hasAddress() {
        return isElementPresent(addressInfo);
    }

    public boolean hasReception() {
        return isElementPresent(receptionInfo);
    }

    public boolean hasPhone() {
        return isElementPresent(phoneInfo);
    }
}