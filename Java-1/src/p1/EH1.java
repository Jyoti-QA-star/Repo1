package p1;

public class EH1 {

	public static void main(String[] args) {
		
		try {
			int i=5/0;
			System.out.println(i);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Execption Handled");

	}
}
	
	
	
	
	
	

