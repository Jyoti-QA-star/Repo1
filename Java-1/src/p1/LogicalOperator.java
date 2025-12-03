package p1;

public class LogicalOperator {
	public static void main(String[] args) {
	int A=4;
	int B=6;
	//Logical Operator
	System.out.println(A>B && B>A);//False
	System.out.println(A<B && B>A);//True
	System.out.println(A<B && B<A);//False
	
	//Bitwise Operator
	System.out.println(A>B & B>A);//False
	System.out.println(A<B & B>A);//True
	System.out.println(A<B & B<A);//False
	
	
	
}
}


