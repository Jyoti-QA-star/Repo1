package p1;

public class Constructor3 {
	Constructor3(){
		System.out.println("Default");
		}
	
		Constructor3(int a){
			System.out.println("int");}
		
		Constructor3(String b){
			System.out.println("String");}
		
		Constructor3(Double b){
			System.out.println("Double");}
	

	public static void main(String[] args) {
		Constructor3 C1=new Constructor3();
		Constructor3 C2=new Constructor3(1);
		Constructor3 C3=new Constructor3("Jyoti");
	}

}
