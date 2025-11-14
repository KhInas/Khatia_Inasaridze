import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class FormTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testForm() {
        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName")).sendKeys("Khatia");
        driver.findElement(By.id("lastName")).sendKeys("Inasaridze");
        driver.findElement(By.id("userEmail")).sendKeys("khatia.inasaridze@example.com");
        driver.findElement(By.cssSelector("label[for='gender-radio-2']")).click();
        driver.findElement(By.id("userNumber")).sendKeys("5951234567");

        driver.findElement(By.id("dateOfBirthInput")).click();
        new Select(driver.findElement(By.className("react-datepicker__year-select"))).selectByVisibleText("2024");
        new Select(driver.findElement(By.className("react-datepicker__month-select"))).selectByVisibleText("May");
        driver.findElement(By.cssSelector(".react-datepicker__day--001:not(.react-datepicker__day--outside-month)")).click();

        WebElement submit = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
        String text = driver.findElement(By.className("modal-content")).getText();

        Assert.assertTrue(text.contains("Khatia Inasaridze"));
        Assert.assertTrue(text.contains("khatia.inasaridze@example.com"));
        Assert.assertTrue(text.contains("Female"));
        Assert.assertTrue(text.contains("5551234567"));
        Assert.assertTrue(text.contains("01 May,2024"));
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

    private static class WebDriverManager {
    }

    private class WebDriverWait {
    }

    private class WebDriver {
    }
}
