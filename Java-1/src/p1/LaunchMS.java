package p1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LaunchMS {
	
	//Need to install microsoft edge browser then go to help-about msedge-check version then go to google-download driver for egde-extract-run

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Jyoti\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        WebDriver driver=new EdgeDriver();
		driver.get("https://www.google.co.in/maps");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}

}
