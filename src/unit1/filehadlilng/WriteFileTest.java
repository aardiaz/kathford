package unit1.filehadlilng;

import java.io.FileOutputStream;
import java.io.IOException;

public class WriteFileTest {
	
	/*
	 *  ------------ ByteStream classes -----------------
	 * a. FileInputStream  : read file
	 * b. FileOutputStream : write file
	 */
	
	public static void main(String[] args) throws IOException {
		
		FileOutputStream file = new FileOutputStream("hello.txt");
		file.write("Good Morning".getBytes());
		
		file.close();
		System.out.println("success");
		
	}

}
