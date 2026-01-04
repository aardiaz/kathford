package unit1.array;

import java.util.Arrays;

public class ArrayWithMethod {
	
	public static void main(String[] args) {
		
		sum(new int[] {5,67,8,97,6,5,6,7,89});
	    int odds[] = getOddNumsFrom1To100();
	    System.out.println(Arrays.toString(odds));
	}
	
	//array as argument
	 static void  sum(int[] values) {
		  
		  int s = 0;
		  for(int x : values) {
			  s+=x;
		  }
		  
		  System.out.println("Total sum = "+s);
	  }
	
	//array as return type
	 static int[]  getOddNumsFrom1To100() {
		 
		   int odds[] = new int[50];
		   int j = 0;
		   
		 for(int i=1; i<=100; i++) {
			 
			 if(i%2 != 0) {
				 odds[j] = i;
				 j++;
			 }
		 }
		 return odds;
	 }

}
