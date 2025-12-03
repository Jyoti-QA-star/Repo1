package p1;

import org.testng.annotations.Test;

public class TestNG3 {     //Execution is depend upon the priority thaat we set
	 @Test(priority=-10)
	  public void f() {
	System.out.println("f");//1
	  }
	  @Test(priority=1)
	  public void A() {
		  System.out.println("A");//4
	  }
	  @Test(priority=-5)
	  public void B() {
		  System.out.println("B");//2
	  }
	  @Test(priority=0)
	  public void D() {
		  System.out.println("Jyoti");//3
	  }
	  @Test(priority=2)
	  public void C() {
		  System.out.println("Rahi");//5
	  }
	  @Test(priority=3)
	  public void Z() {
		  System.out.println("Rohit");//6
	  }
	  @Test(priority=4)
	  public void a() {
		  System.out.println(" a method");//7
	  }
	  @Test
	  public void X() {
		  System.out.println(" 0 priority");
		  
	  }
	  
	  
}
