package p1;

public class Abstraction2 extends Abstract1 {

	public static void main(String[] args) {
		Abstraction2 Ab2= new Abstraction2();
		Ab2.eat();
		Ab2.add(10, 20);

	}

	
	void eat() {
		System.out.println("Eating");
		System.out.println("Reading");
	}

}
