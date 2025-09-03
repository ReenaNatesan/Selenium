package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoIconDisPlay {
	public static void main(String[] args) throws InterruptedException {;
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://online.actitime.com/nithya/login.do");
		Thread.sleep(3000);
		boolean logostatus=driver.findElement(By.xpath("//div[@class='atLogoImg']")).isDisplayed();
		System.out.println(logostatus);
	}

}
