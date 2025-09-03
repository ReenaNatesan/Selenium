package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoFileUpLoad {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.krninformatix.com/sample");
		Thread.sleep(3000);
		
		driver.findElement(By.id("brow")).sendKeys("C:\\class selenium\\sample.html");
	}

}
