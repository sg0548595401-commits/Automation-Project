import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BtlBranchesTest extends BaseTest {

    @Test
    @DisplayName("בדיקת ניווט לדף סניפים")
    public void testNavigateToBranches() {
        try {
            // אתחול דף הבסיס
            BtlBasePage basePage = new BtlBasePage(driver);

            // שימוש בפונקציה שבנינו ב-BtlBasePage למעבר לסניפים
            BranchesPage branchesPage = basePage.clickBranches();

            // בדיקה שה-URL מכיל "snifim" (בנוסף לבדיקת הכותרת שיש בתוך המחלקה)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            boolean isUrlCorrect = wait.until(ExpectedConditions.urlContains("snifim"));

            Assertions.assertTrue(isUrlCorrect, "ה-URL אינו מכיל את המילה 'snifim' - ייתכן שהניווט נכשל");

        } catch (Throwable e) {
            // במקרה של כישלון: צילום מסך ושמירה עם שם הטסט
            ScreenshotHelper.takeScreenshot(driver, "testNavigateToBranches_Failure");
            throw e; // חובה לזרוק את השגיאה כדי שהטסט יסומן כנכשל
        }
    }

    /**
     * משימה 5: בדיקת כניסה לסניף ובדיקת המידע המוצג
     * תוצאה צפויה: מוצגות כתובת, קבלת קהל, מענה טלפוני
     */
    @Test
    @DisplayName("בדיקת פרטי סניף")
    public void testBranchDetails() {
        try {
            // אתחול וניווט
            BtlBasePage basePage = new BtlBasePage(driver);
            BranchesPage branchesPage = basePage.clickBranches();

            // כניסה לסניף הראשון ברשימה
            BranchDetailsPage detailsPage = branchesPage.clickFirstBranch();

            // בדיקות ספציפיות לקיום המידע (לפי ההוראות)
            Assertions.assertTrue(detailsPage.hasAddress(), "חסר מידע על כתובת הסניף");
            Assertions.assertTrue(detailsPage.hasReception(), "חסר מידע על קבלת קהל");
            Assertions.assertTrue(detailsPage.hasPhone(), "חסר מידע על מענה טלפוני");

        } catch (Throwable e) {
            // במקרה של כישלון: צילום מסך ושמירה עם שם הטסט
            ScreenshotHelper.takeScreenshot(driver, "testBranchDetails_Failure");
            throw e; // חובה לזרוק את השגיאה כדי שהטסט יסומן כנכשל
        }
    }
}