package p1;

public class Array3 {
	static int i[]= {1,2,3,4};
public static void passingarraytomethod(int i[]) {
	int a=i[0];
	for(int b=0; b<i.length;b++) {
		if(a>i[b]) {
			System.out.println(a);	
		}else {
			System.out.println("Java");	
	}

	}		
}
public static void main(String[] args) {
	passingarraytomethod(i)	;
}
}

