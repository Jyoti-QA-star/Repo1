package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Jyoti\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		/* driver.get("https://practice.expandtesting.com/checkboxes#google_vignette");
		 driver.findElement(By.xpath("//input[@type='checkbox'][@id='checkbox1']")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.xpath("//input[@type='checkbox'][@id='checkbox2']")).click();*/
		 driver.get("https://testautomationcentral.com/demo/checkboxes.html");
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("/html/body/div[2]/main/div/div[2]/div/label[1]/input")).click();
	}

}
