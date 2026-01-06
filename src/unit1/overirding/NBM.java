package unit1.overirding;

public class NBM extends CentralBank{

	  @Override
	void getBankName() {
		System.out.println("NBM Bank");;
	}
	  
	  @Override
	void getInterestRate() {
		System.out.println("20%");
	}
}
