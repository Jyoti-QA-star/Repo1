package p1;

public class Array2 {

	public static void main(String[] args) {
		int A[]= {1,2,3,4,5};//int type Array
		String []S= {"Jyoti","Rahi","JAVA"};//String type array
	
		
		//Find out the length of an Array
		System.out.println(A.length);
		int B=S.length;
		System.out.println(B);
		
		
		//Print a particular element
		System.out.println(A[1]);//2
		System.out.println(S[0]);//"Jyoti"
		
		
		//Replacing the element
		
		S[0]= "Automation";
		System.out.println(S[0]);
		
		
	}

}
