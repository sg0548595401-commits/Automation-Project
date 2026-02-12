import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InsuranceCalculatorPage extends BtlBasePage {

    // --- אלמנטים ---
    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    // --- שלב 1 ---
    @FindBy(xpath = "//label[contains(., 'תלמיד ישיבה')]")
    private WebElement yeshivaStudentLabel;

    @FindBy(xpath = "//label[contains(., 'זכר')]")
    private WebElement genderMaleLabel;

    @FindBy(xpath = "//*[contains(., 'תאריך לידה')]/following::input[1]")
    private WebElement birthDateInput;

    // --- שלב 2 ---
    @FindBy(xpath = "//input[@value='False']/following-sibling::label")
    private WebElement disabilityNoLabel;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    // --- פונקציית עזר ללחיצה חזקה (קריטי למעבר שלבים) ---
    private void forceClick(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            // גלילה למרכז
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            Thread.sleep(500);
            // לחיצה רגילה
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (Exception e) {
            System.out.println("לחיצה רגילה נכשלה, מפעיל JS Click...");
            // לחיצת גיבוי
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    private void clickContinue() {
        System.out.println("לוחץ על כפתור 'המשך'...");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // מציאת הכפתור
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@value='המשך' or @value='חשב']")));

        forceClick(btn);

        // המתנה קצרה לוודא שהלחיצה נקלטה
        try { Thread.sleep(1500); } catch (InterruptedException e) {}
    }

    public String getPageTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        return pageTitle.getText();
    }

    // --- מילוי השלבים ---

    public void fillStepOne(String dateOfBirth) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("ממלא שלב 1 (פרטים אישיים)...");

        forceClick(yeshivaStudentLabel);
        forceClick(genderMaleLabel);

        wait.until(ExpectedConditions.visibilityOf(birthDateInput));
        birthDateInput.clear();
        birthDateInput.sendKeys(dateOfBirth);

        clickContinue();
    }

    public void fillStepTwo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("מחכה לטעינת שלב 2 (נכות)...");

        // וידוא שהגענו לשלב 2
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOf(disabilityNoLabel),
                    ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "נכות")
            ));
        } catch (Exception e) {
            System.out.println("אזהרה: כותרת שלב 2 לא זוהתה בוודאות.");
        }

        System.out.println("בוחר 'לא'...");
        forceClick(disabilityNoLabel);

        clickContinue();
    }

    public boolean verifyResults(String expectedNi, String expectedHealth, String expectedTotal) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("ממתין לתוצאות החישוב...");

        // נחכה שהתוצאות יופיעו (מזהים לפי הופעת Class של תוצאות או המילה 'סה"כ')
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.className("CalcResult")),
                    ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "סה\"כ")
            ));
        } catch (Exception e) {
            System.out.println("לא זוהה דף התוצאות! (Timeout)");
        }

        String pageText = driver.findElement(By.tagName("body")).getText();

        boolean niFound = pageText.contains(expectedNi);
        boolean healthFound = pageText.contains(expectedHealth);
        boolean totalFound = pageText.contains(expectedTotal);

        System.out.println("--- תוצאות הבדיקה ---");
        System.out.println("ציפיתי לביטוח לאומי: " + expectedNi + " -> נמצא? " + niFound);
        System.out.println("ציפיתי לביטוח בריאות: " + expectedHealth + " -> נמצא? " + healthFound);
        System.out.println("ציפיתי לסה\"כ: " + expectedTotal + " -> נמצא? " + totalFound);

        // אם נכשל, נדפיס את מה שכן מצאנו כדי להבין מה הסכומים המעודכנים
        if (!totalFound) {
            System.out.println("\n*** שגיאה: הסכומים לא תואמים! הנה הטקסט שנמצא בדף: ***");
            // מדפיס חלק מהטקסט כדי לא להעמיס
            int index = pageText.indexOf("סה\"כ");
            if (index != -1) {
                System.out.println(pageText.substring(Math.max(0, index - 100), Math.min(index + 100, pageText.length())));
            } else {
                System.out.println("המילה 'סה\"כ' לא נמצאה בדף. האם עברנו שלב?");
            }
        }

        return niFound && healthFound && totalFound;
    }
}