package p1;

public class EH3 {

	public static void main(String[] args) {
		
		
		//we can use try & catch block even if exception is present or not
		try {
			String s="Java";
			System.out.println(s);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Exception handled");
		
        try {
			int i=9/0;
			System.out.println(i);
		
        }finally {
        	System.out.println("Finally");
        }
	}
	}


