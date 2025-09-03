package Demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoRadioButton {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.krninformatix.com/sample");
		Thread.sleep(3000);
		
		boolean radiobtnstatus=driver.findElement(By.id("female")).isSelected();
	    System.out.println(radiobtnstatus);
	    
	    Thread.sleep(3000);
	    driver.findElement(By.id("female")).click();
		boolean radiobtnstatus1=driver.findElement(By.id("female")).isSelected();
	    System.out.println(radiobtnstatus1);

	    Thread.sleep(3000);
	    driver.findElement(By.id("female")).click();
		boolean radiobtnstatus2=driver.findElement(By.id("female")).isSelected();
	    System.out.println(radiobtnstatus2);

	    
		
		
		
	}

}
