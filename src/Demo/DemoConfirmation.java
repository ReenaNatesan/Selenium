package Demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoConfirmation {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.krninformatix.com/selenium/testing");
 		Thread.sleep(3000);
 		
 		  driver.findElement(By.xpath("//button[text()='Generate Confirm Box']")).click();
		  Thread.sleep(3000);
		  Alert alt = driver.switchTo().alert();
		  alt.dismiss();
	      driver.findElement(By.xpath("//button[text()='Generate Confirm Box']")).click();
		  Thread.sleep(3000);
		  String confirmation = alt.getText();
		  System.out.println(confirmation);
		  alt.accept();

 		  	}

}
