package p1;

public class RelationalOperator {

	public static void main(String[] args) {
	int J=2;
	int K=4;
	String S="JAVA";
	String T="java";
	if(J >=K) {
		System.out.println("True");
		}
	
		else {
			System.out.println("False");			
		}	
	if (S ==T) {
		System.out.println("same");	
	}
	else {
		System.out.println("Not Same");
	}
if (S.equals(T)) {
	System.out.println("Same");
}
else {
	System.out.println("not same");
}
if (S.equalsIgnoreCase(T)) {
	System.out.println("Same");
}
else {
	System.out.println("not same");
}
	}
}


