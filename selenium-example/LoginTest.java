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

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @Test
    public void loginReussi() {
        WebElement username = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("username")));
        username.sendKeys("student");

        WebElement password = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("password")));
        password.sendKeys("Password123");

        WebElement submit = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("submit")));
        submit.click();

        wait.until(ExpectedConditions.urlContains("logged-in-successfully"));

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));

        Assert.assertEquals(heading.getText(), "Logged In Successfully");
    }

    @Test
    public void loginEchoue() {
        WebElement username = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("username")));
        username.sendKeys("wrongUser");

        WebElement password = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("password")));
        password.sendKeys("Password123");

        WebElement submit = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("submit")));
        submit.click();

        WebElement error = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("error")));

        Assert.assertTrue(error.getText().contains("Your username is invalid!"));
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
