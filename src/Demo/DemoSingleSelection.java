package Demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoSingleSelection {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("windoe.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.krninformatix.com/sample");
		Thread.sleep(3000);
		
		WebElement singleselect = driver.findElement(By.id("city"));
		Select dd=new Select(singleselect);
		Thread.sleep(3000);
		dd.selectByIndex(2);
		Thread.sleep(3000);
		dd.selectByValue("4");
		Thread.sleep(3000);
		dd.selectByVisibleText("Chennai");
		
		
		List<WebElement> alloptions=dd.getOptions();
	    int  si=alloptions.size();
	    for(int i=0;i<si;i++) {
	    	WebElement option = alloptions.get(i);
	    	String te = option.getText();
	    	System.out.println(te);
	    }
		
	}

}
