package p1;

public class EH4 {

	public static void main(String[] args) {
		
		int i=10;
		try {
			if(i<5) {
				throw new ArithmeticException("Not Applicable");//Throw keyword use to define customized exception
			}else{
            System.out.println("Applicable");

				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Throws");
		
		
		try {
			if(i>5) {
				throw new ArithmeticException("Not Applicable");
			}else{
			System.out.println("Applicable");
		}
		}
			catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
}
}
