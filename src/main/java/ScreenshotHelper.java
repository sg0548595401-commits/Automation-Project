import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotHelper {

    public static void takeScreenshot(WebDriver driver, String testName) {
        TakesScreenshot camera = (TakesScreenshot) driver;
        File screenshot = camera.getScreenshotAs(OutputType.FILE);

        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String fileName = "screenshots/" + testName + "_" + timestamp + ".png";

        try {
            File destination = new File(fileName);

            // --- התיקון החשוב: יצירת התיקייה אם היא איננה ---
            if (destination.getParentFile() != null) {
                destination.getParentFile().mkdirs();
            }

            FileHandler.copy(screenshot, destination);
            System.out.println("צילום מסך נשמר: " + destination.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("נכשל בצילום מסך: " + e.getMessage());
        }
    }
}