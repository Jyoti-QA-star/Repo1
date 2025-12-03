package p1;

public class Object2 {

	public static void main(String[] args) {
		Object2 O1=new Object2();  //Create multiple objects
		O1.A1();
		Object2 O2=new Object2();
		O2.A1();
		Object2 O3=new Object2();
		O3.A1();
		A2();
	}
	public void A1() {
		int i=5;
		System.out.println(i);
	}
public static void A2() {
	System.out.println("RAHI");
}
}

