import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BtlUnemploymentTest extends BaseTest {

    @Test
    @DisplayName("בדיקת מחשבון דמי אבטלה")
    public void testUnemploymentCalculator() {
        try {
            BtlBasePage basePage = new BtlBasePage(driver);
            UnemploymentCalculatorPage calcPage = basePage.navigateToUnemploymentCalculator();
            String date = "01/" + LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("MM/yyyy"));
            calcPage.fillDetails(date);
            calcPage.fillSalaries("10000");
            Assertions.assertTrue(calcPage.verifyResultsLabels(), "התוצאות לא הוצגו כראוי!");
        } catch (Throwable e) {
            ScreenshotHelper.takeScreenshot(driver, "Unemployment_Error");
            throw e;
        }
    }

    // --- התיקון כאן: חזרנו ל'אמהות' ב-CSV ---
    @ParameterizedTest
    @CsvSource({
            "אבטלה, אבטלה, ''",
            " דמי לידה,  דמי לידה ,הריון",       // הקישור הוא 'אמהות', הכותרת בדף היא 'הריון, לידה ואימוץ'
            "ילדים, ילדים, משפחה",
            "נכות, נכות, פגיעה",
            "סיעוד, סיעוד, ''"
    })
    @DisplayName("בדיקת ניווט לקטגוריות")
    public void testCategoryNavigation(String categoryLinkText, String expectedTitle1, String expectedTitle2) {
        try {
            BtlBasePage basePage = new BtlBasePage(driver);
            basePage.navigateToCategory(categoryLinkText);

            String actualTitle = basePage.getPageTitle();
            System.out.println("בדף '" + categoryLinkText + "' התקבלה כותרת: " + actualTitle);

            boolean match1 = actualTitle.contains(expectedTitle1);
            boolean match2 = (expectedTitle2 != null && !expectedTitle2.isEmpty()) && actualTitle.contains(expectedTitle2);

            Assertions.assertTrue(match1 || match2,
                    "הכותרת בדף (" + actualTitle + ") לא תואמת לציפיות (" + expectedTitle1 + ")");

        } catch (Throwable e) {
            ScreenshotHelper.takeScreenshot(driver, "Nav_Fail_" + categoryLinkText);
            throw e;
        }
    }
}