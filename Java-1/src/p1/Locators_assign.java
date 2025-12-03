package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_assign {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Jyoti\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
	      driver.get("https://www.Google.com");
	     // driver.findElement(By.id("APjFqb")).sendKeys("Selenium");
		//driver.get("https://www.Facebook.com");
		//driver.findElement(By.name("email")).sendKeys("Jyoti patil");
		//driver.findElement(By.name("login")).click();
		/* driver.get("https://www.youtube.com");
		driver.findElement(By.name("search_query")).sendKeys("Taheyung");*/
		//driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
	     driver.findElement(By.linkText("Gmail")).click();
	     driver.navigate().back();
	      Thread.sleep(2000);
	      driver.findElement(By.partialLinkText("Image")).click();
	      
	 
		
		 

	}

}
