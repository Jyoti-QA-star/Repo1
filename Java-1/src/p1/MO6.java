package p1;

public class MO6 extends MO5 {

	public static void main(String[] args) {
		System.out.println(MO5.add(10, 20));
		System.out.println(MO5.add(10.5, 20.5));
		//Print A to Z
		for(char C='A'; C<='Z'; C++){
			System.out.print(C+ "  ");}
		System.out.println(" ");
		//Print 1 to20
		for(int i=0; i<=20; i++) {
			System.out.print(i+ " ");
		}
		
	}
	

}

