package p1;

public class Inheritance4 extends Inheritance3 {
	public void Multiplication(int x, int y) {
		z=x*y;
		System.out.println("Multiply=" + " " +z );
	}

	public static void main(String[] args) {
		int x=10, y=20;
		
		Inheritance4 I4=new Inheritance4();
		I4.additon(x, y);
		I4.substraction(x, y);
		I4.Multiplication(x, y);
		I4.Multiplication(10, 20);
		
	}

}
