import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SearchResultsPage extends BtlBasePage {

    // תיקון: שינוי מ-css ל-tagName כדי למצוא כל כותרת h1 בדף
    @FindBy(xpath = "//div[@id='mainContent']//h1")
    private WebElement resultsHeader;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getResultsTitleText() {
        // הוספת המתנה מפורשת (Explicit Wait) כדי לוודא שהדף נטען לפני שמחפשים
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(resultsHeader));

        return resultsHeader.getText().trim();
    }
}