package Demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoAllcheck {
	public static void main(String[] args) throws InterruptedException {
	    WebDriver driver=new FirefoxDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.krninformatix.com/learn");
	    Thread.sleep(3000);
	    
	    List<WebElement> allcheck = driver.findElements(By.xpath("//input[@type='checkbox']"));
	    int si = allcheck.size();
	    for(int i=0;i<si;i++){
	    	WebElement checkbox = allcheck.get(i);
	    	checkbox.click();
	    }
	    
		}

	}



