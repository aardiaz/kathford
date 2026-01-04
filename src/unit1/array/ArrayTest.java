package unit1.array;

import java.util.Scanner;

public class ArrayTest {
	
	public static void main(String[] args) {
		
		//store and print age of 5 students
		
		//create array
		int age[] = new int[5];
		
		//use to read data from user/console/keyboard
		Scanner sc = new Scanner(System.in);
		
		//write data in array
		for(int i=0; i<age.length; i++) {
			
			System.out.println("Enter your age ");
		    age[i] = sc.nextInt();
		}
		
		//read data from array
		int total = 0;
		for(int x : age) {
			System.out.println(x);
			total +=x;
		}
		
		System.out.println("Total = "+total);
	}

}
