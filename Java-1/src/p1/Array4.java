package p1;

public class Array4 {

	public static void main(String[] args) {
		
		//Multidimensional Array
		
		int i[][]= {{1,2,3,4},{11,12,13,14},{10,20,30,40}};
		
		//Total number of rows
	     int Row=i.length;
	     System.out.println("Total Rows=" + Row);
	     
	     
	     //Toatal number of columns
	     int column=i[0].length;
	     System.out.println("Total Columns=" + column);
	     
	     //print all elements in matrix form
	     //outer loop
	     for(int b=0;b<Row;b++) {
	    	 //innnerloop
	    	 for(int c=0;c<column;c++) {
	    		 System.out.println(i[b][c]+ " ");
	    	 }
	    	 System.out.println();
	    	 
	     }
		}
	
	
		

	

}
