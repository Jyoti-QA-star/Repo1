package p1;

public class Mor2 extends Mor1{
	
	public void eat() {
		System.out.println("you are eating");
	}

	public static void main(String[] args) {
		Mor2 m1=new Mor2();
	m1.eat();
	Mor1 m2=new Mor1();
	m2.eat();

	}

}
