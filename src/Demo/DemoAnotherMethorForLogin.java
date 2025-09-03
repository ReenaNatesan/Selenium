package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
public class DemoAnotherMethorForLogin {
	public static void main(String[] args) {
		WebDriver driver=new FirefoxDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement un=driver.findElement(By.id("username"));
		un.sendKeys("student");
		WebElement pwd=driver.findElement(By.id("password"));
		pwd.sendKeys("Password123");
		WebElement loginbtn=driver.findElement(By.id("submit"));
		loginbtn.click();
	}

}

