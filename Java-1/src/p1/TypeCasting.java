package p1;

public class TypeCasting {

	public static void main(String[] args) {
		int a=10;
		double b=a;//int to double casting
		System.out.println(b); 
		float c=a;//int to float casting
		System.out.println(c);
		
		//int to string conversion
		int i=20;
		String S=String.valueOf(i);
		System.out.println(S.length());
		System.out.println(S);
		
		//String to int conversion
		String J="100";
		int R=Integer.parseInt(J);
		System.out.println(R);
		System.out.println(J.length());
		
		

	}

}
