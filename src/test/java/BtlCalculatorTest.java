import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public class BtlCalculatorTest extends BaseTest {

    @Test
    @DisplayName("חישוב דמי ביטוח לתלמיד ישיבה")
    public void testYeshivaStudentCalculation() {
        try {
            BtlBasePage basePage = new BtlBasePage(driver);

            // 1. ניווט למחשבון
            InsuranceCalculatorPage calculatorPage = basePage.navigateToCalculator();

            // אימות שהגענו לדף הנכון (לפי הכותרת מהתמונה ששלחת)
            String title = calculatorPage.getPageTitle();
            Assertions.assertTrue(title.contains("חישוב דמי ביטוח"),
                    "הכותרת לא תואמת. התקבל: " + title);

            // 2. הגרלת תאריך לידה (גיל 18-70)
            long minDay = LocalDate.now().minusYears(70).toEpochDay();
            long maxDay = LocalDate.now().minusYears(18).minusDays(1).toEpochDay();
            long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay);
            LocalDate randomDate = LocalDate.ofEpochDay(randomDay);
            String dateString = randomDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            System.out.println("מבצע חישוב עבור תאריך לידה: " + dateString);

            // 3. ביצוע שלב 1
            calculatorPage.fillStepOne(dateString);

            // 4. ביצוע שלב 2
            calculatorPage.fillStepTwo();

            // 5. אימות תוצאות (43, 120, 163)
            boolean isMatch = calculatorPage.verifyResults("43", "120", "163");

            Assertions.assertTrue(isMatch,
                    "הסכומים שהתקבלו במחשבון אינם תואמים לציפיות!");

        } catch (Throwable e) {
            // צילום מסך בכישלון
            ScreenshotHelper.takeScreenshot(driver, "testYeshivaStudent_Failure");
            throw e;
        }
    }
}