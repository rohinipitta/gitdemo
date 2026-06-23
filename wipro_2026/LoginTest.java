package Maven.wipro_2026;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    WebDriver driver;

    // Create Logger object
    Logger log = LogManager.getLogger(LoginTest.class);

    @Test
    public void loginTest() {

        log.info("Test execution started");

        driver = new ChromeDriver();
        log.info("Chrome browser launched");

        driver.get("https://www.google.com");
        log.info("Navigated to Google");

        String title = driver.getTitle();
        log.info("Page Title is: " + title);

        driver.quit();
        log.info("Browser closed");

        log.info("Test execution completed");
    }
}