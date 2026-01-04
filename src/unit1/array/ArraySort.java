package unit1.array;

import java.util.Arrays;

public class ArraySort {
	public static void main(String[] args) {
		
		int values[] = {3,4,54,65,6,56,76,76,85,46,78,65,4,67};
		
		Arrays.sort(values);
		
		System.out.println(Arrays.toString(values));
		
		Arrays.fill(values, 8000);
		System.out.println(Arrays.toString(values));
		
		Arrays.fill(values, 3, 8, 900);
		System.out.println(Arrays.toString(values));
		
		int[]  array1 = Arrays.copyOf(values, 5);
		System.out.println(Arrays.toString(array1));
		
	  int[] array2	= Arrays.copyOfRange(values, 4, 10);
		System.out.println(Arrays.toString(array2));
	}

}
