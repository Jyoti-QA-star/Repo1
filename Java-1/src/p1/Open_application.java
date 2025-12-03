package p1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open_application {

	public static void main(String[] args) throws InterruptedException {
		
		//Set property of chrome browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Jyoti\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        
		//launch interface of chrome browser
		WebDriver driver=new ChromeDriver();
		
		//open url using "get" method
		driver.get("https://www.facebook.com/");
		
		//maximize the window
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		//delete all cookies
		driver.manage().deleteAllCookies();
		
		//open url using "navigate" method
		Thread.sleep(2000);
		driver.navigate().to("https://www.facebook.com/");
		
		//refresh the page
		Thread.sleep(2000);
		driver.navigate().refresh();
		
		//navigate to back
		Thread.sleep(2000);
		driver.navigate().back();
		
		//navigate to forward
		Thread.sleep(2000);
		driver.navigate().forward();
		
		//fetach current url
		System.out.println(driver.getCurrentUrl());
		
		//fetch title
		System.out.println(driver.getTitle());
		
		//close the browser
		Thread.sleep(2000);
		driver.close();
	}

}
