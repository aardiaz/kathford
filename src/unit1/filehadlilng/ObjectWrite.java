package unit1.filehadlilng;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ObjectWrite {
	
	/*
	 * -------- to read and write objects ---------------
	 * 
	 *   a. ObjectOutputStream : write object
	 *   b. ObjectInputStream : read object
	 */
	
	public static void main(String[] args) throws FileNotFoundException, IOException {
		
		User u = new User();
		u.setId(454);
		u.setUsername("admin");
		u.setPassword("erer34");
		
		ObjectOutputStream  objfile = new ObjectOutputStream(new FileOutputStream("user.txt"));
		objfile.writeObject(u);
		
		objfile.close();
		System.out.println("user object write success");
		
	}

}
