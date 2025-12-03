package p1;

public class Array1 extends AS1 {

	public static void main(String[] args) {
		//Declaring an array
		int i[]= new int[5];
		Array1 ar1=new Array1();
		
		
		
		//find the size of an array
		System.out.println(i.length);
		
		//Print default value of an array
		for(int a=0;a<i.length;a++) {
			System.out.println(i[a]);
		}
		
		//defining value to an array
		i[0]=11;
		i[1]=12;
		i[2]=13;
		i[3]=14;
		i[4]=15;
		//System.out.println(i[5]); //we will get error(java.lang.ArrayIndexOutOfBoundsException)
		
		//print all the values
		for(int a=0; a<i.length; a++) {
	System.out.println(i[a]);	
		}	
}
}


