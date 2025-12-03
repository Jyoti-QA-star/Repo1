package p1;

public class UnaryOperator1 {

	public static void main(String[] args) {
int a=1;
int b=10;
int c=3;
System.out.println(a++);//1,2
System.out.println(++a);//3,3
System.out.println(a++ + ++a);//3,4,5,5
System.out.println(b++ + ++a);//10,11,9,9
System.out.println(b);//11
System.out.println(c);//3
System.out.println(c--);//3,2
System.out.println(c);//2


}

}
