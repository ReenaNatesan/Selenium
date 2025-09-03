package Demo;

import java.time.Duration;

import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoScroll {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev");
		Duration duration = Duration.ofSeconds(30);
		driver.manage().timeouts().implicitlyWait(duration);
	      JavascriptException jse = (JavascriptException)driver;
	      jse.executescript("window.scrollBy(0,25");
	}

}
