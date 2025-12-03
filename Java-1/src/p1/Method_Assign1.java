package p1;

public class Method_Assign1 {

	public static void main(String[] args) {
	designation();
	Method_Assign1 obj2=new Method_Assign1();
	obj2.empID();

	}
	public static void designation() {
		System.out.println("Designation");
		Method_assign2.name();
		Method_assign2 obj1=new Method_assign2();
		obj1.address();
		
	}
	public void empID() {
		System.out.println("empID");
		Method_assign2 obj1=new Method_assign2();
		obj1.address();
		Method_assign2.name();
	}

}
