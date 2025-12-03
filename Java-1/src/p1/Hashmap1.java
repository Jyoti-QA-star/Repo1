package p1;

import java.util.HashMap;

public class Hashmap1 {

	public static void main(String[] args) {
		HashMap<Integer,String> hm =new HashMap<Integer,String>();
		hm.put(1,"Java");
		hm.put(2, "Automation");
		hm.put(3, "TestNG");
		System.out.println(hm.get(1));
		System.out.println(hm.get(2));
		System.out.println(hm.get(5));
		
	}

}
