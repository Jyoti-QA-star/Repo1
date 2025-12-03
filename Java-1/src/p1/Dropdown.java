package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
public static void main(String[]args) throws Exception {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Jyoti\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.facebook.com");
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//a[@role='button'][@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
	 Thread.sleep(2000);
	// driver.findElement(By.xpath("//select[@name='birthday_day']")).click();
	 //Thread.sleep(2000);
	 driver.findElement(By.xpath("//select[@name='birthday_day']")).sendKeys("26");
	 WebElement Dropdown=driver.findElement(By.xpath("//select[@name='birthday_day']"));
	 Select BM=new Select(Dropdown);
	 BM.selectByVisibleText("1");
	 Thread.sleep(2000);
	 BM.selectByValue("2");
	 Thread.sleep(2000);
	 BM.selectByIndex(5);
	
	 
	 
	 
}

}
