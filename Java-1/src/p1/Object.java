package p1;

public class Object {
	int i=100;
	

	public static void main(String[] args) {
	Object V1=new Object();   // Syntax to create an object is : Classname refname=new Classname();
	V1.M1();
	int N=V1.i;
	System.out.println(V1.i);
	System.out.println(N);
	}
	public void M1() {
		double d=90.00;
		System.out.println(d);
	}

}
