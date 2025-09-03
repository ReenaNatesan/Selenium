package Demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoMultiSelection {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.krninformatix.com/sample");
		Thread.sleep(3000);
		
		WebElement multiselect = driver.findElement(By.id("cities"));
		Select dd=new Select(multiselect);
		Thread.sleep(3000);
		dd.selectByIndex(2);
		Thread.sleep(3000);
		dd.selectByValue("4");
		Thread.sleep(3000);
		dd.selectByVisibleText("Chennai");
		
		//Thread.sleep(3000);
		//dd.deselectAll();
		
		List<WebElement> alloptions=dd.getAllSelectedOptions();
	    int  si=alloptions.size();
	    for(int i=0;i<si;i++) {
	    	WebElement option = alloptions.get(i);
	    	String te = option.getText();
	    	System.out.println(te);
	}

}
}
