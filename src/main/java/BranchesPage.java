import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class BranchesPage extends BtlBasePage {

    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    // אנו מחפשים קישור (a) שיש לו את הקלאס SnifName
    @FindBy(css = "a.SnifName")
    private List<WebElement> branchLinks;

    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return pageTitle.getText().contains("סניפים");
    }

    public BranchDetailsPage clickFirstBranch() {
        // לולאה למקרה שהסניף הראשון מוסתר (למשל בתצוגת מובייל)
        for (WebElement link : branchLinks) {
            if (link.isDisplayed()) {
                link.click();
                return new BranchDetailsPage(driver);
            }
        }
        throw new RuntimeException("לא נמצאו סניפים גלויים ברשימה!");
    }
}