package p1;

public class Operator2 {

	public static void main(String[] args) {
	
		//Logical operator (Act like AND operator and does not check second condition if first condition is false)
		int A=20;
		int B=30;
		System.out.println(A>B && B>A);
		System.out.println(A>10 && B>A);
		
		//Bitwise Operator(Always check 2nd condition whether 1St condition is true/false)
		System.out.println(A>B & B>A);
		System.out.println(A>10 & B>A);

		
	}
	
	

	}


