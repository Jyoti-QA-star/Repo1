package p1;

import java.util.ArrayList;
import java.util.List;


public class List1 {
	public static void main(String[] args) {
		List <Integer>Ls1=new ArrayList<Integer>();
		Ls1.add(100);
		Ls1.add(200);
		Ls1.add(200);//Duplicate value is allowed
		System.out.println(Ls1);
		List <String>Ls2=new ArrayList<String>();
		Ls2.add("Rohit");
		Ls2.add("Rahi");
		Ls2.add("Jyoti");
		Ls2.add("Java");
		Ls2.add("Rohit");//allow duplicate value
		Ls2.add("Sun");
		Ls2.add("MOON");
		System.out.println(Ls2);//Sequence is maintained
		
	}

}
