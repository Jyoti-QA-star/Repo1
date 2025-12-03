package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drodown_assign {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Jyoti\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		/*driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		driver.findElement(By.xpath("//option[@value='DZA']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//option[@value='ALA']")).click();*/
		driver.get("https://demoqa.com/select-menu");
		driver.findElement(By.xpath("//select[@id='oldSelectMenu']")).sendKeys("Green");
	    WebElement color=driver.findElement(By.xpath("//select[@id='oldSelectMenu']"));
	    Select cr=new Select(color);
	    Thread.sleep(2000);
	    cr.selectByIndex(0);
	    Thread.sleep(4000);
	    cr.selectByIndex(1);
	    
	    
		

	}

}
