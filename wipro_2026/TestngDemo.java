package Maven.wipro_2026;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestngDemo {
@Test
public void tesng() {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.google.com/");
}
}
