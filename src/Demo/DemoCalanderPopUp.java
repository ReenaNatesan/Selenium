package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoCalanderPopUp {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.com");
		driver.findElement(By.id("onward_cal")).click();
		driver.findElement(By.xpath("(//span[text()='26'])[2])")).click();
				WebDr
	}

}
