package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoAction {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.krninformatix.com");
	    
	    WebElement CoursesOffered = driver.findElement(By.xpath("//a[text()='Courses Offered']"));
	    Actions act=new Actions(driver);
	    act.moveToElement(CoursesOffered).perform();
	    Thread.sleep(3000);
	    act.contextClick(CoursesOffered).perform();
	    Thread.sleep(3000);
	    act.sendKeys(Keys.ARROW_DOWN).perform();
	    Thread.sleep(3000);
	    act.sendKeys(Keys.ENTER).perform();
	    
	    act.sendKeys(Keys.ALT).build();
	    act.sendKeys(Keys.CONTROL).build();
	    act.sendKeys(Keys.DELETE).perform();
		
	}

}
