package p1;

public class LogicalOperator2 {

	public static void main(String[] args) {
		int A=10;
		int B=20;
		int C=5;
		
		//Logical Operator
		System.out.println(A<B && ++A<C);
		System.out.println(A);
		System.out.println(A>B && ++A<C);
		System.out.println(A);
		
		//Bitwise Operator
		System.out.println(A<B & ++A<C);
		System.out.println(A);
		System.out.println(A>B & ++A<C);
		System.out.println(A);
		

	}

}
