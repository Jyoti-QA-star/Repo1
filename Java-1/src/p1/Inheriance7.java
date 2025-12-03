package p1;

public class Inheriance7 extends Inheritance6 {
	public void eat() {
		System.out.println("I am Eating");
	}
  
	
	
	//Multilevel inheritance
	public static void main(String[] args) {
		Inheriance7 I7=new Inheriance7();
		I7.read();
		I7.write();
		I7.eat();
	}

}
