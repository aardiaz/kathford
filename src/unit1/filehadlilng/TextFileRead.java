package unit1.filehadlilng;

import java.io.FileWriter;
import java.io.IOException;

public class TextFileRead {
	
	/*
	 * ------------- Character Stream classes ---------
	 * a. FileReader : read file
	 * b. FileWriter : write file
	 */
	
	public static void main(String[] args) throws IOException {
		
		FileWriter  file = new FileWriter("employee.txt",true);
		
		file.write("Id = 3434\n");
		file.write("Name = Roman Thapa\n");
		file.write("Company = Meta\n");
		file.write("Salary = 900000\n");
		
		file.close();
		System.out.println("success");
	}

}
