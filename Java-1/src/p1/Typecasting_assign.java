package p1;

public class Typecasting_assign {

	public static void main(String[] args) {
		byte b=10;
		int i=b;
		float f=i;
		double k=(double)f;//Manual type casting
		String S=String.valueOf(f);
		System.out.println(f);
		System.out.println(S);
		System.out.println(k);
		String S1="200";
		int D=Integer.parseInt(S1);
		System.out.println(D);
		System.out.println(S.length());
		
		//data loss
		double o=10.50;
		int x=(int) o; // decimal point is loss bcause of narrowing double to int
		System.out.println(x);

	}

}
