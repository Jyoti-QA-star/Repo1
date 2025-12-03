package p1;

public class EH_Assignment {

	public static void main(String[] args) {
		int Age=16;
		if (Age<18) {
			throw new ArithmeticException("Not ellgible");
		}else {
			System.out.println("Eligible");
		}
	
	}

}
