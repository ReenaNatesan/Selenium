package Demo;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoToolTip1 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
        WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.gsmarena.com/samsung-phones-9.php");
		Thread.sleep(2000);
		
		
		String attributes = driver.findElement(By.xpath("//img[contains(@src,'s25-edge')]")).getAttribute("title");
		System.out.println(attributes);
	}

}
