package p1;

import java.util.Hashtable;

public class Hashtable1 {

	public static void main(String[] args) {
		Hashtable<Integer,String>ht=new Hashtable<Integer,String>();
		ht.put(1,"Rahi");
		ht.put(2,"Rohit");
		System.out.println(ht.get(1));
		System.out.println(ht.get(2));
	}

}
