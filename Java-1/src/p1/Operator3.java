package p1;

public class Operator3 {

	public static void main(String[] args) {
	int A=10;
	int B=20;
	int C=30;
		
		//Relational Operator(Comapre all the values)
	System.out.println(A<=B+C);  //True
	System.out.println(A>=B);  //False
	System.out.println(A==B);  //False
	System.out.println(A!=B);  //True
	System.out.println(A<B);   //True
	System.out.println(A>B);   //False
	
	//Teranary Operator (We use if else statement)
	if(A>B) {
		System.out.println("A is less than B");}
	else {
		System.out.println("A");}
	
	if(A<30) {
		System.out.println("A is less than 30");	
	}
	else {
		System.out.println("30");
	}
	
	}
}


