package Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoFirefox {
	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","C:\\class selenium\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
	}

}
