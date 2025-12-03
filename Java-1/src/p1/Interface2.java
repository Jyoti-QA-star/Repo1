package p1;

public class Interface2 implements Interface1{

	
	public void a() {
		System.out.println("a");
		
	}

	
	public void b() {
		System.out.println("b");
		
	}
	public static void main(String[]args) {
		Interface2 I2=new Interface2();
		I2.a();
		I2.b();
	}


}
