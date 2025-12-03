package p1;

public class Method2 {
	int i=10;

	public static void main(String[] args) {
		Method1 M1=new Method1();
		M1.A2();  //call instance method from another class
		Method1.A1(); //call static method from another class
	}
}
