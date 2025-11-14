package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlertTests {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String MY_NAME = "Khatia Inasaridze";

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testAlertWithTextBox() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        WebElement promptTab = driver.findElement(By.xpath("//a[text()='Alert with Textbox']"));
        promptTab.click();

        WebElement promptButton = driver.findElement(By.cssSelector("#Textbox button"));
        promptButton.click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(MY_NAME);
        alert.accept();

        WebElement resultElement = driver.findElement(By.id("demo1"));
        String actualResultText = resultElement.getText();
        String expectedAssertionText = "Hello " + MY_NAME + " How are you today";

        Assert.assertTrue(actualResultText.contains(MY_NAME));
        Assert.assertEquals(actualResultText, expectedAssertionText);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
