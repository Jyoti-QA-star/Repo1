package p1;

public class BreakStatement2 {

	public static void main(String[] args) {
	
		//outer loop
		for(int i=2; i<=7; i++) {
			
			//inner loop
			for(int j=3; j<=8; j++) {
				if (i==4 && j==5) {
					break;
				}
				System.out.println(i+ "  " + j);
			}
			System.out.println("Control came out from inner loop");
		}
System.out.println("Control came out from outer loop");
	}

}
