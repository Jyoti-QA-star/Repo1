package p1;

public class Operator_Quiz {

	public static void main(String[] args) {
	int a=10;
	int b=20;
	int c=30;
	int length=8;
	int Width=4;
	System.out.println((a+b+c)/3);  //Calculate avrage of 3 numbers
	int Area=length*Width;   //Calculate area
	int perimeter=2*(length*Width); //calculate perimerter
	System.out.println("Area: " + Area);
	System.out.println("Paerimeter:"  + perimeter);
	
	int d=3;
	int e=4;
	System.out.println("d:" +d);
	System.out.println("e:" +e);
	d=d+e;//7
	e=d-e;//3
	d=d-e;//4
    System.out.println("d:" +d);
	System.out.println("e:" +e);		
	}
}
