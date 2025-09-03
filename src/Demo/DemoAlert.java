package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoAlert {
      public static void main(String[] args) throws InterruptedException {
    	  WebDriver driver=new FirefoxDriver();
    	  driver.manage().window().maximize();
  		  driver.get("https://www.krninformatix.com/selenium/testing");
  		  Thread.sleep(3000);
  		  
  		  driver.findElement(By.xpath("//button[text()='Generate Alert Box']")).click();
  		  Thread.sleep(3000);
  		  driver.switchTo().alert().accept();
  		  driver.findElement(By.xpath("//button[text()='Generate Alert Box']")).click();
  		  Thread.sleep(3000);
  		  String alert = driver.switchTo().alert().getText();
  		  System.out.println(alert);
 		  driver.switchTo().alert().accept();



  		  

  		  
      }
}
