package p1;

public class Operator1 {

	public static void main(String[] args) {
		int A=10;
		int B=20;
		
		//Unary Operator
		System.out.println(A++);//10,11
		System.out.println(++A);//12,12
		System.out.println(B++);//20,21
		System.out.println(B);//21
		
		//Arithmatic Operator(Perform all Arithmatic operations
		A=10;
		B=20;
		int i=A+B;
		System.out.println(i);   //30
		System.out.println(B-A); //10
		System.out.println(A*B); //200
		System.out.println(B/A); //2
		System.out.println(B%A); //2
		
		//Assignment Operator (Perform all artimatic operations & value is assigned
		
		A=10;
		B=2;
		A +=3;
		System.out.println(A); //13
		A +=4;  //17
		System.out.println(A);  
		A *=2;  //34
		System.out.println(A);
		A /=2;  //17
		System.out.println(A);		
		B -=1;  //1
		System.out.println(B);	
	}
}
