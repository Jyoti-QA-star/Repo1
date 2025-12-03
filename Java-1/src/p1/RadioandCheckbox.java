package p1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class RadioandCheckbox {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Jyoti\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().deleteAllCookies();
		
		//1st way
driver.findElement(By.xpath("//a[text()='Create new account']")).click();
/*driver.findElement(By.xpath("//input[@id='sex'][@value='1']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@id='sex'][@value='2']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@id='sex'][@value='-1']")).click();*/

//2nd way
List<WebElement> radios=driver.findElements(By.xpath("//input[@type='radio']"));
System.out.println("Total radio button:"+ "  "+radios.size());
radios.get(1).click();
Thread.sleep(1000);
radios.get(2).click();
Thread.sleep(1000);
radios.get(-1).click();

//3rd way
List<WebElement> radios1=driver.findElements(By.xpath("//input[@type='radio']"));
for(int i=0;i<radios.size();i++) {
	if(radios.get(i).getText() != null ) {
		radios.get(1).click();
		
	}
	break;
}

		}

}
