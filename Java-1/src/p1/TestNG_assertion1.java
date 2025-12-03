package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG_assertion1 {
  @Test
  public void testcase1() {
	  System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Jyoti\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	String exptext="Facebook helps you connect and share with the people in your life.";
	String Acttext=driver.findElement(By.xpath("//h2[@class='_8eso']")).getText();
	
	//Equal Assertion
	Assert.assertEquals(Acttext, exptext);
	System.out.println("Eqaul assertion pass");
	
	//False assertion
	Assert.assertFalse(driver.findElement(By.xpath("//h2[@class='_8eso']")).isSelected());
	System.out.println("False");
	
	//True Assertion
	Assert.assertTrue(driver.findElement(By.xpath("//h2[@class='_8eso']")).isDisplayed());
	System.out.println("True");
  }
}
