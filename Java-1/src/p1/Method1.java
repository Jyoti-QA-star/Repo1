package p1;

public class Method1 {
	public static void main(String[] args) {
		A1(); //call static method in main(static) method
		Method1 Obj1=new Method1();
		Obj1.A2(); // call instance method in static method
		A4();      //call static method in static method
		
	}
public static void A1 (){
	System.out.println("Static method1");
	int i=10;
	System.out.println(i);
	Method1 Obj1=new Method1();
	Obj1.A2();  
	
}
public void A2() {
	System.out.println("Instance method2");
	A3();   //call instance method in instance method(we can call directly)
}
public void A3() {
	System.out.println("I Method-2");
}
public static void A4() {
	String S="Static-2";
	System.out.println(S);
	System.out.println(S.length()); //Find out the Length of string
}
}
