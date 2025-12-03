package p1;

import org.testng.annotations.Test;

public class TestNG4 {
  @Test
  public void B() {
	  System.out.println("B method");
  }
  @Test(enabled=false)// not execute
  public void C() {
	  System.out.println("C method");
  }
  @Test(invocationCount=2) //it will execute 2 times
  public void F() {
	  System.out.println("Execute 2 times");
  }
  @Test(invocationCount=0) // Not execute
  public void G() {
	  System.out.println("G method");
  }
}
