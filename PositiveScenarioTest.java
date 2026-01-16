import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import java.io.File;

public class PositiveScenarioTest {

    public static void main(String[] args) throws Exception {

        // STEP 1: Setup Edge WebDriver
        System.setProperty("webdriver.edge.driver", "C:\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        // STEP 2: Launch the web page
        driver.get("file:///C:/Users/Dell/OneDrive/Documents/Desktop/registration/index.html");

        // STEP 3: Fill all valid fields
        driver.findElement(By.id("firstName")).sendKeys("John");
        driver.findElement(By.id("lastName")).sendKeys("Doe");
        driver.findElement(By.id("email")).sendKeys("john.doe@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9876543210");

        // Gender
        driver.findElement(By.xpath("//input[@value='Male']")).click();

        // Country → State → City
        new Select(driver.findElement(By.id("country"))).selectByVisibleText("India");
        new Select(driver.findElement(By.id("state"))).selectByVisibleText("Punjab");
        new Select(driver.findElement(By.id("city"))).selectByVisibleText("Chandigarh");

        // Passwords (matching)
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("confirmPassword")).sendKeys("Password123");

        // Accept Terms & Conditions
        driver.findElement(By.id("terms")).click();

        // STEP 4: Submit the form
        driver.findElement(By.id("submitBtn")).click();

        // STEP 5: Validate success message
        WebElement successMsg = driver.findElement(By.id("successMessage"));
        System.out.println("Success Message: " + successMsg.getText());

        // STEP 6: Validate form reset
        String firstNameValue = driver.findElement(By.id("firstName")).getAttribute("value");
        System.out.println("First Name after submit: " + firstNameValue);

        // STEP 7: Scroll to top for clean screenshot
       // ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        //Thread.sleep(1000);

        // STEP 8: Capture screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        src.renameTo(new File("success-state.png"));

        // STEP 9: Close browser
        driver.quit();
    }
}
