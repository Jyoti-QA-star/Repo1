package p1;

import java.util.HashSet;
import java.util.Set;

public class Set1 {

	public static void main(String[] args) {
		Set<String> S1=new HashSet<String>();
		S1.add("Rohit");
		S1.add("Rahi");
		S1.add("Jyoti");
		S1.add("Java");
		S1.add("Rohit");//Ignore duplicate value
		S1.add("Sun");
		S1.add("MOON");
		System.out.println(S1);//sequence not maintained

	}

}
