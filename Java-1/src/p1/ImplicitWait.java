package p1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Jyoti\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.Google.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(15,TimeUnit.SECONDS);//use to check Webelment is correct or not if correct then it will not wait
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Java");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//textarea[@id='APjFqbj123']")).sendKeys("Automation Testing");//here throws NosuchElementException after wait of 15 seconds
		
	}

}
