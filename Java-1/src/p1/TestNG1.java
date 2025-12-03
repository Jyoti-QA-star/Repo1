package p1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG1 {
  @Test
  public void f() {
	  System.out.println("Test case 1");  
  }
  
	  @BeforeTest 
	  public void A1() {
		  System.out.println("Beforetest");
	  }
	  @AfterTest
	  public void A2() {
		  System.out.println("Aftertest");
	  }
	  @BeforeSuite
	  public void A3() {
		  System.out.println("Before suite");
	  }
	  @AfterSuite
	  public void A4() {
		  System.out.println("Aftersuite");
	  }
	  @BeforeClass
	  public void A5() {
		  System.out.println("Beforeclass");
	  }
	  @AfterClass
	  public void A6() {
		  System.out.println("Afterclass");
	  }
	  @BeforeMethod
	  public void A7() {
		  System.out.println("Beforemethod");
	  }
	  @AfterMethod
	  public void A8() {
		  System.out.println("Aftermethod");
	  }
	  
  }

