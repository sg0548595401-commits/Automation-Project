import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BtlBasePage extends BasePage {

    // --- אלמנטים קבועים ---
    @FindBy(id = "TopQuestions")
    private WebElement searchField;

    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    private WebElement searchButton;

    @FindBy(id = "ctl00_Topmneu_BranchesHyperLink")
    private WebElement branchesLink;

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    // --- פונקציית עזר: לחיצה חכמה (גלילה + JS) ---
    private void forceClick(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            Thread.sleep(500);
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (Exception e) {
            System.out.println("לחיצה רגילה נכשלה, מפעיל JS Click...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    // --- פונקציות קיימות ---
    public void searchInSite(String textToSearch) {
        searchField.clear();
        searchField.sendKeys(textToSearch);
        searchButton.click();
    }

    public void clickMainMenu(MainMenu menu) {
        String xpathExpression = "//nav//a[contains(text(), '" + menu.getMenuText() + "')]";
        WebElement menuItem = driver.findElement(By.xpath(xpathExpression));
        menuItem.click();
    }

    public void clickSubMenu(String subMenuText) {
        WebElement subMenuItem = driver.findElement(By.partialLinkText(subMenuText));
        subMenuItem.click();
    }

    public BranchesPage clickBranches() {
        branchesLink.click();
        return new BranchesPage(driver);
    }

    public String getPageTitle() {
        return driver.findElement(By.tagName("h1")).getText();
    }

    // --- משימה 6 ---
    public InsuranceCalculatorPage navigateToCalculator() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement menu = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText("קצבאות והטבות")));
            forceClick(menu);
            WebElement subMenu = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText("דמי ביטוח לאומי")));
            forceClick(subMenu);
        } catch (Exception e) {}

        WebElement calculatorLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(., 'מחשבון') or (contains(., 'חישוב') and contains(., 'דמי ביטוח'))]")));
        forceClick(calculatorLink);
        return new InsuranceCalculatorPage(driver);
    }

    // --- משימה 7 ---
    public UnemploymentCalculatorPage navigateToUnemploymentCalculator() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            WebElement menu = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText("קצבאות והטבות")));
            forceClick(menu);
        } catch (Exception e) {}

        WebElement unemploymentLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText("אבטלה")));
        forceClick(unemploymentLink);

        try {
            WebElement calcLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a[href*='AvtalaCalcNew']")));
            forceClick(calcLink);
        } catch (Exception e) {
            WebElement indexLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("a[href*='AvtCalcIndex'], a[href*='Calculators']")));
            forceClick(indexLink);
            WebElement specificLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("a[href*='AvtalaCalcNew']")));
            forceClick(specificLink);
        }
        return new UnemploymentCalculatorPage(driver);
    }

    // --- משימה 8: הניווט המתוקן עם XPath ---
    public void navigateToCategory(String categoryLinkText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("מנווט לקטגוריה: " + categoryLinkText);

        // 1. כניסה לדף הראשי
        try {
            WebElement mainCategory = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.partialLinkText("קצבאות והטבות")));
            forceClick(mainCategory);
        } catch (Exception e) {
            System.out.println("אולי כבר בדף הראשי...");
        }

        // 2. לחיצה על הקטגוריה - שימוש ב-XPath חכם
        // מחפש כל תגית A שמכילה את הטקסט (כולל רווחים ואלמנטים פנימיים)
        try {
            String xpath = "//a[contains(., '" + categoryLinkText + "')]";
            WebElement categoryLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
            forceClick(categoryLink);
            System.out.println("נלחץ הקישור: " + categoryLinkText);
        } catch (Exception e) {
            throw new RuntimeException("לא הצלחתי למצוא את הקישור '" + categoryLinkText + "'. שגיאה: " + e.getMessage());
        }
    }
}