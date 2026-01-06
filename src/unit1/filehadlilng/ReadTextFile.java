package unit1.filehadlilng;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadTextFile {
	
	public static void main(String[] args) throws IOException {
		
		FileReader  file = new FileReader("user.csv");
		BufferedReader  br = new BufferedReader(file);
		
		String line;
		while((line=br.readLine()) != null) {
			System.out.println(line);
		}
		
		
		
	}

}
