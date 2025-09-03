package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAttributes {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.krninformatix.com/sample");
		Thread.sleep(3000);
		
		
		String attributes = driver.findElement(By.xpath("//a[text()='Google']")).getAttribute("class");
		System.out.println(attributes);
	}
	

}
