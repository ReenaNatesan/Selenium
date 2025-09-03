package Demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoAllLink {
	public static void main(String[] args) throws InterruptedException {
    WebDriver driver=new FirefoxDriver();
    driver.manage().window().maximize();
    driver.get("https://www.krninformatix.com");
    
    List<WebElement> allLink = driver.findElements(By.xpath("//a"));
    int si = allLink.size();
    for(int i=0;i<si;i++){
    	WebElement link = allLink.get(i);
    	String Te = link.getText();
    	System.out.println(Te);
    }
    
	}

}
