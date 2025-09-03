package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoToolTip2 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\class selenium\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/redmi-watch-move-1-85-premium-amoled-14-day-battery-best-accuracy-dual-core-processor-smartwatch/p/itm013acf097d879?pid=SMWHB4YTRWFHFQGY&lid=LSTSMWHB4YTRWFHFQGYP1QQWN&marketplace=FLIPKART&store=ajy%2Fbuh&srno=b_1_2&otracker=browse&fm=organic&iid=en_uIRKAYjfy0TDJkhgLSL-OHji9sO_uhTMpG-6Clf4ODx6_RUSW3xbiOqXyOjSd71_MPiMhjyKy8-PlcXUTRua_Q%3D%3D&ppt=browse&ppn=browse");
        Thread.sleep(3000);		
		
		String attribut = driver.findElement(By.xpath("//span[@class='question']")).getText();
		System.out.println(attribut);
	}

}
