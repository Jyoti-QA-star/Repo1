package p1;

public class EC1 {
String name;
int i;
final int a=2;
public void a() {
	//a=5;//can not change the value of final varible
}
//final method
final void add() {
	System.out.println("Final method");
}

public void setName(String s) {
	this.name=s;
	this.i=2;
	String name="Jyoti";
	System.out.println(name);
	System.out.println(i);
	System.out.println(a);
}

public String getName() {
	return name;	
}

}
