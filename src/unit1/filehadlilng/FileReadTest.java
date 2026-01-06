package unit1.filehadlilng;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class FileReadTest {
	
	public static void main(String[] args) throws IOException {
		
		FileInputStream file = new FileInputStream("splogfile.log");
		BufferedInputStream br = new BufferedInputStream(file);
		
		  int data;
		  while((data=br.read()) != -1) {
			  
			  System.out.print((char)data);
		  }
	}

}
