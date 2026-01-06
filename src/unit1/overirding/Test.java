package unit1.overirding;

public class Test {
	
	public static void main(String[] args) {
		
		//static or early binding of object
		PrabhuBank  pb = new PrabhuBank();
		pb.getBankName();
		pb.getInterestRate();
		
		//up-casting
		CentralBank bank = new PrabhuBank();
		
		printBankInfo(bank);
	}
	
	//dynamic or late binding of object
    //runtime polymorphism
	static void printBankInfo(CentralBank  bank) {
		bank.getBankName();
		bank.getInterestRate();
	}
}
