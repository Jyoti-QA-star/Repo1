package p1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownHandling {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Jyoti\\Download\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		//1st way
		driver.findElement( By.xpath("//select[@id='month']")).sendKeys("Dec");
		
		//2nd way By using list 
		List<WebElement> month=driver.findElements(By.xpath("//select[@id='month']/option"));
		month.get(2).click();
		System.out.println("size:"+ "  "+month.size());
		
		//3rd way(By creating an Object
		WebElement Bm=driver.findElement(By.xpath("//select[@id='month']"));
		Select Month=new Select(Bm);
		Month.selectByIndex(0);
		Thread.sleep(2000);
		Month.selectByValue("9");
		Thread.sleep(2000);
		Month.selectByVisibleText("Nov");
		
	}

}
