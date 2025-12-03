package p1;

public class Method3 {


	
	public static void main(String[] args) {
		A1(5,10);
		A1(10,20);	
		Method3 S1=new Method3();
		S1.A2("Jyoti", "Rohit");
		
	}
	public static void A1(int a,int b) {
		int d=(a + b);
		System.out.println("Sum:"  + d );
	}
	public void A2(String F,String G) {
		System.out.println(F +" " + G);
	}


}
