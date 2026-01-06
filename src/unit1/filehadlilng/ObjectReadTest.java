package unit1.filehadlilng;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class ObjectReadTest {
	
	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		
		FileInputStream file = new FileInputStream("user.txt");
		ObjectInputStream  objfile = new ObjectInputStream(file);
		
		User u = (User)objfile.readObject();
		System.out.println(u);
		
	}

}
