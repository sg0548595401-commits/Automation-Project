import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class UnemploymentCalculatorPage extends BtlBasePage {

    // --- שלב 1 ---

    // תיקון: זיהוי לפי הטקסט שליד השדה (הכי אמין שיש)
    // מחפשים אלמנט שמכיל 'תאריך הפסקת העבודה' ואז לוקחים את ה-input שבא אחריו
    @FindBy(xpath = "//*[contains(text(), 'תאריך הפסקת העבודה')]/following::input[1]")
    private WebElement stopWorkDateInput;

    // בחירת "מעל 28"
    @FindBy(xpath = "//label[contains(text(), 'מעל 28') or contains(text(), 'מעל גיל 28')]")
    private WebElement ageOver28Label;

    // כפתור המשך
    @FindBy(xpath = "//input[@value='המשך'] | //button[contains(., 'המשך')]")
    private WebElement continueButton;

    // --- שלב 2 ---
    @FindBy(css = "table input[type='text']")
    private List<WebElement> salaryInputs;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    private void safeClick(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        try { Thread.sleep(500); } catch (Exception e) {}
        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public void fillDetails(String date) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("ממלא פרטים...");

        // המתנה וניקוי השדה לפני ההזנה
        wait.until(ExpectedConditions.visibilityOf(stopWorkDateInput));
        stopWorkDateInput.clear();
        stopWorkDateInput.sendKeys(date);
        System.out.println("הוזן תאריך: " + date);

        // בחירת גיל
        safeClick(ageOver28Label);
        System.out.println("נבחר גיל 28+");

        // המשך
        safeClick(continueButton);
    }

    public void fillSalaries(String amount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("ממלא משכורות...");

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("table input[type='text']"), 0));

        for (WebElement input : salaryInputs) {
            if (input.isDisplayed() && input.isEnabled()) {
                input.clear();
                input.sendKeys(amount);
            }
        }

        safeClick(continueButton);
    }

    public boolean verifyResultsLabels() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        System.out.println("בודק תוצאות...");

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("CalcResult")));
        } catch (Exception e) {
            System.out.println("לא נמצא Class='CalcResult', בודק טקסט כללי...");
        }

        String pageText = driver.findElement(By.tagName("body")).getText();

        return pageText.contains("שכר יומי ממוצע") &&
                pageText.contains("דמי אבטלה ליום") &&
                pageText.contains("דמי אבטלה לחודש");
    }
}