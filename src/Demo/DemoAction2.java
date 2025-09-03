package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoAction2 {
	
	public static void main (String[] args) throws InterruptedException {
	WebDriver driver=new FirefoxDriver();
	driver.manage().window().maximize();
    driver.get("https://www.krninformatix.com");
    
    driver.findElement(By.xpath("//a[text()='Branches']")).click();
    Thread.sleep(3000);

    driver.findElement(By.xpath("//a[text()='Marathahalli']")).click();
    Thread.sleep(3000);
   
    WebElement selenium = driver.findElement(By.xpath("//a[text()='Selenium-Training-in-Marathahalli']"));
    Actions act=new Actions(driver);
    act.moveToElement(selenium).perform();
    Thread.sleep(3000);
    act.contextClick(selenium).perform();
    Thread.sleep(3000);

    act.sendKeys("T").perform();
    
    act.sendKeys(Keys.ALT).build();
    act.sendKeys(Keys.CONTROL).build();
    act.sendKeys(Keys.DELETE).perform();    
       
    
	}

}
