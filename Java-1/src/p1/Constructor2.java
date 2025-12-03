package p1;

public class Constructor2 {
	int id;
	String Name;
	String Address;
	
	Constructor2(){
		System.out.println("Default Constructor");
	}
	
	//Parameterized Constructor
	Constructor2(int a,String b,String c){
		this.id=a;
		Name=b;
		Address=c;
	}
	
	public void nonstatic() {
		System.out.println(id+"  "+Name+ "  "+Address+ "  ");
	}

	public static void main(String[] args) {
		Constructor2 C1=new Constructor2();
		Constructor2 C2=new Constructor2(1,"Jyoti","Java");
		C2.nonstatic();
		Constructor2 C3=new Constructor2(1,"Jyo","Rohit");
		C3.nonstatic();
	}

}
