package unit1.filehadlilng;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class FileTest {
	
	/*
	 *  ------------ to processing files ----------------
	 * a. File
	 * b. Files
	 */
	
	public static void main(String[] args) throws IOException {
		
		File file = new File("hello.txt");
		
		System.out.println(file.exists());
		
		//create folder
		File  dir = new File("e://kathfordfiles");
		dir.mkdir();
		
		System.out.println("folder created");
		
		//get all file names from folder
		String[]  fileNames = dir.list();
		System.out.println(Arrays.toString(fileNames));
		
		//get all files from folder
		File[] files = dir.listFiles();
		
		 for(File fl : files) {
			 
			 //Files.readString(Path.of(fl.getAbsolutePath()));
			 System.out.println(Files.readString(Path.of(fl.getAbsolutePath())));
		 }
		 
		 //delete file
		// Files.delete(Path.of("hello.txt"));
		 
		 //copy file
		 Files.copy(Path.of("employee.txt"), Path.of("newemp.txt"));
		
	}

}
