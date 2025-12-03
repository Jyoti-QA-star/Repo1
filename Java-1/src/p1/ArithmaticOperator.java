package p1;

public class ArithmaticOperator {
	int a=2;
	static int b=4;

	public static void main(String[] args) {
		System.out.println(b);
		ArithmaticOperator J=new ArithmaticOperator();
		System.out.println(J.a);//2
		System.out.println(J.a+b);//6
		System.out.println(J.a-b);//-2
		System.out.println(J.a*b);//8
		System.out.println(b/J.a);//2

	}

}
