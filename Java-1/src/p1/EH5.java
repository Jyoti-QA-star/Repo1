package p1;

public class EH5 {

	public static void main(String[] args) 
		throws ArithmeticException,NullPointerException,Exception{
		
			try {
				int i=9/0;
				System.out.println(i);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}System.out.println("R");
		}

	}


