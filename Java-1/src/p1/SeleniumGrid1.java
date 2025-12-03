package p1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.net.URL;



public class SeleniumGrid1 {
	@DataProvider(parallel=true)
	public String[][] sendData(){
		return new String[][] {
			{"Email_1","chrome"},{"Email_2","chrome"}
		};
	}
			@Test(dataProvider="sendData")
public void login(String username,String browsername) throws Exception {
ChromeOptions opt=new ChromeOptions();
			@SuppressWarnings("deprecation")
			RemoteWebDriver driver=new RemoteWebDriver(
					new URL("http://localhost:4444/"),opt);
			driver.get("https:www.facebook.com");
			driver.findElement(By.id("email")).sendKeys(username);
		
	}
	
	
	
		
	}
	


