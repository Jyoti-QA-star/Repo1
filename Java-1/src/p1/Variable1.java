package p1;

public class Variable1 {
	String S="Automation"; //Defining the Global Variable(Global variable should be declared outside the method body)
	static int V=90;       //Defining Static variable(We define or declare static variable in outside method body only)

	public static void main(String[] args) {
	int A; //Declaring  Local Variable
	A=20;
	int B=10; //Defining Local Variable
	System.out.println(A);
	System.out.println(B);
	System.out.println(V);
	Variable1 V1=new Variable1(); //Create object to call non static variable in main method
	System.out.println(V1.S);	
	}

}

