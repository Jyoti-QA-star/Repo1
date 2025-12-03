package p1;

public class EH2 {

	public static void main(String[] args) {
		
	try {
		int i=10/0;
		System.out.println(i);
	} catch (Exception e) {
		e.printStackTrace();
	}finally {
		System.out.println("Finally will execute always");// Finally we can use before or after catch block
	}

	System.out.println("Exeption handled");
	
	try {
		int i=9/00;
		System.out.println(i);
	} 
	finally{
		System.out.println("before catchblock");
	
	}
		
	}
	
	}


