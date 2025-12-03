package p1;

public class BreakStatement {

	public static void main(String[] args) {
		for(int i=2; i<6; i++) {
			if(i==5) {
				break;
			}
			System.out.println(i);
		}
		System.out.println("Control came out from loop"); 
	}
}
