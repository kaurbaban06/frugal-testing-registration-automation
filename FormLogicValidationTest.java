import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import java.io.File;

public class FormLogicValidationTest {

    public static void main(String[] args) throws Exception {

        // STEP 1: Setup Edge WebDriver
        System.setProperty("webdriver.edge.driver", "C:\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        // STEP 2: Launch application
        driver.get("file:///C:/Users/Dell/OneDrive/Documents/Desktop/registration/index.html");

        // STEP 3: Country → State validation
        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("USA");

        Select state = new Select(driver.findElement(By.id("state")));
        System.out.println("State options count: " + state.getOptions().size());

        // STEP 4: State → City validation
        state.selectByVisibleText("Texas");
        Select city = new Select(driver.findElement(By.id("city")));
        System.out.println("City options count: " + city.getOptions().size());

        // STEP 5: Password strength validation
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("pass");
        Thread.sleep(1000);

        WebElement strengthText = driver.findElement(By.id("strengthText"));
        System.out.println("Password Strength: " + strengthText.getText());

        // STEP 6: Wrong Confirm Password
        driver.findElement(By.id("confirmPassword")).sendKeys("wrongpass");
        Thread.sleep(1000);

        WebElement passwordError = driver.findElement(By.id("passwordError"));
        System.out.println("Confirm Password Error: " + passwordError.getText());

        // STEP 7: Verify submit button disabled
        WebElement submitBtn = driver.findElement(By.id("submitBtn"));
        System.out.println("Submit button enabled: " + submitBtn.isEnabled());

        // STEP 8: Scroll & Screenshot (optional proof)
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        src.renameTo(new File("logic-validation.png"));

        // STEP 9: Close browser
        driver.quit();
    }
}
