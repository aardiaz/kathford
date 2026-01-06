package unit1.abstraction;

public class Test {
	
	public static void main(String[] args) {
		
		CentralBank  bank = new LaxmiBank();
		bank.getInterestRate();
		bank.getBankName();
		
		UserService service = new UserServiceImpl();
		service.addUser();
		service.deleteUser();
		
		
//		CommonService  cs = new UserServiceImpl();
//		cs.print();
		
		
	}

}
