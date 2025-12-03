package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Jyoti\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.facebook.com");
		 driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@id='sex'][@value='1']")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@id='sex'][@value='2']")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@id='sex'][@value='-1']")).click();
		driver.quit();
		 
		 
		 
		 
		 

	}

}
