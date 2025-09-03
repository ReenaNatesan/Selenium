package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoBrowerAction {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("http://www.krninformatix.com");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='About us']")).click();
		Thread.sleep(3000);
        driver.navigate().forward();
		Thread.sleep(3000);
        driver.navigate().refresh();
		Thread.sleep(3000);
        driver.close();
	}

}
