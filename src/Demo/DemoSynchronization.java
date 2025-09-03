package Demo;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class DemoSynchronization {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("web.chrome.driver","C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Duration duration=Duration.ofSeconds(30);
		driver.manage().timeouts().implicitlyWait(duration);
		driver.get("https://online.actitime.com/nithya/login.do");
		driver.findElement(By.id("username")).sendKeys("nithyahrkumar29@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("nithya");
		driver.findElement(By.id("loginButton")).click();
		
		WebDriver wait=new WebDriverWait(driver,25);
		wait.until(Expectioncondition.visibilityofElementlocated(By.id("logout.link")));
		//Thread.sleep(3000);
		driver.findElement(By.id("logoutLink")).click();
		
		driver.findElement(By.id("username")).sendKeys("nithyahrkumar29@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("nithya");
		driver.findElement(By.id("loginButton")).click();
		
		Wait<WebDriver>WaitFluent=new FluentWait<WebDriver>(driver).withTimeout(30,TimeUnit.SECONDS).pollingEvery(5,TimeUnit.SECONDS)
				.ignoring(NoSuchElementException.class);
		WaitFluent.util(ExpectedCondition.visibilityofElementocation(By.id("loginButton")));
		driver.findElement(By.id("loginButton")).click();

	}


}
