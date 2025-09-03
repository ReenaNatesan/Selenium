package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoCheckBox {
	public static void main(String[] args) throws InterruptedException {
		System.getProperty("webdriver.chrome.driver","C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.krninformatix.com/sample");
		Thread.sleep(3000);
		
		boolean chkboxstatus=driver.findElement(By.id("rep")).isSelected();
		System.out.println(chkboxstatus);
		
		Thread.sleep(3000);
		driver.findElement(By.id("rep")).click();
		boolean chkboxstatus1=driver.findElement(By.id("rep")).isSelected();
		System.out.println(chkboxstatus1);
		
		Thread.sleep(3000);
		driver.findElement(By.id("rep")).click();
		boolean chkboxstatus2=driver.findElement(By.id("rep")).isSelected();
		System.out.println(chkboxstatus2);
		
		if(!chkboxstatus2) {
			driver.findElement(By.id("rep")).click();
		}
	}

}
