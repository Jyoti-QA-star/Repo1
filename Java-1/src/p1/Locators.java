package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Jyoti\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
      driver.get("https://www.facebook.com");
      driver.manage().window().maximize();
     /* driver.findElement(By.id("email")).sendKeys("Jyoti@1234");
      driver.findElement(By.id("pass")).sendKeys("Rj@123");
      driver.findElement(By.name("login")).click();*/
      driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
      driver.navigate().back();
     // Thread.sleep(2000);
     // driver.navigate().forward();
      driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
      Thread.sleep(3000);
      driver.findElement(By.xpath("//a[text()='Forgotten account?']")).click();
      
	}

}
