import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
    // Instance of WebDriver accessible to inheriting classes
    protected WebDriver driver;

    // Constructor receiving the driver
    public BasePage(WebDriver driver) {
        this.driver = driver;
        // Initializing elements decorated with @FindBy
        PageFactory.initElements(driver, this);
    }
}