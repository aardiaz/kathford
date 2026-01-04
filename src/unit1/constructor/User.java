package unit1.constructor;

public class User {
	
	//instance variables
	String username;
	String password;
	
	//----------- default constructor -----------------
	User(){
		username = "root";
		password = "123";
	}
	
	User(String un){
		username =un;
	}
	
	//-------------- parameterized constructor -----------------
	User(String username, String password){
		
		//this(); //default constructor
		//this(4545,5656);//parameterized constructor
		
		this.username = username;
		this.password = password; //instance variables
		
		//this.printUser();//instance method
		
		/*
		 * ------------ this keyword -------------------
		 * # 'this' represents current object
		 * # we can use 'this' keyword as :
		 *   a. to call instance variables
		 *   b. to call instance methods
		 *   c. to call constructors
		 */
	}
	
	void printUser() {
		System.out.println("UserName = "+username);
		System.out.println("Password = "+password);
	}
	
	public static void main(String[] args) {
		User u = new User("hari","88888");
		u.printUser();
		
		new User("kkkk").printUser();
		
		
		 //------------  Object class ------------------
		/**
		 * Class {@code Object} is the root of the class hierarchy.
		 * Every class has {@code Object} as a superclass. All objects,
		 * including arrays, implement the methods of this class.
		 *
		 */
	}
}
