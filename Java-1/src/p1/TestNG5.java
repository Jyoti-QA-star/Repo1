package p1;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG5 {
  @Test
  public void A() {
	  Assert.assertTrue(4<2);
	  System.out.println("condition is true");
  }
  @Test(dependsOnMethods="A")
	public void B(){
	System.out.println("B method");
  }
  @Test
  public void C()
{
	  Assert.assertTrue(2<10);
	  System.out.println("True");
}
  @Test(dependsOnMethods="C")
  public void D() {
	  System.out.println("False");
  }
}
