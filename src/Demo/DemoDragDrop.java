package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public interface DemoDragDrop {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.dhtmlgoodies.com/submitted-scripts/i-google-like-drag-drop/index.html");
		
		driver.findElement(By.xpath("//div[@id='block-1')"));

	}

}
