package p1;

public class EC2 extends EC1 {
	
	//Final method can not override
	/*final void add() {
		System.out.println("final");
	}*/

	public static void main(String[] args) {
		EC2 e2=new EC2();
		e2.add();
		e2.setName("Java");
		e2.getName();
			
		
	}

}
