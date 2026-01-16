import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import java.io.File;

public class RegistrationTest {

    public static void main(String[] args) throws Exception {

        // STEP 1: Set Edge WebDriver path 
        System.setProperty("webdriver.edge.driver", "C:\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();

        // STEP 2: Launch the web page (use file:/// for local HTML)
        driver.get("file:///C:/Users/Dell/OneDrive/Documents/Desktop/registration/index.html");
        driver.manage().window().maximize();

        // STEP 3: Print Page URL + Title
        System.out.println("Page URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());

        // STEP 4: Fill the form (Last Name skipped intentionally)
        driver.findElement(By.id("firstName")).sendKeys("John");
        // lastName skipped

        driver.findElement(By.id("email")).sendKeys("john@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9876543210");

        // Gender checked
        driver.findElement(By.xpath("//input[@value='Male']")).click();

        // Country → State → City
        new Select(driver.findElement(By.id("country"))).selectByVisibleText("India");
        new Select(driver.findElement(By.id("state"))).selectByVisibleText("Punjab");
        new Select(driver.findElement(By.id("city"))).selectByVisibleText("Chandigarh");

        // Password fields
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("confirmPassword")).sendKeys("Password123");

        // Accept Terms
        driver.findElement(By.id("terms")).click();

        // STEP 5: Click Submit
        driver.findElement(By.id("submitBtn")).click();

        // STEP 6: Validate error message
        WebElement lastNameError = driver.findElement(By.id("lastNameError"));
        System.out.println("Last Name Error Message: " + lastNameError.getText());
        
     // Scroll to Last Name field before screenshot
        WebElement lastNameField = driver.findElement(By.id("lastName"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'instant', block:'center'});",
                lastNameField
        );

        // Small wait to ensure UI update
        Thread.sleep(1000);

        // STEP 7: Capture Screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        src.renameTo(new File("error-state.png"));

        // STEP 8: Close browser
        driver.quit();
    }
}
