package methodoverriding;

public class CentralBank {
	String getBankName() {
		return "Central Bank";
	}
	int getInterestRate() {
		return 0;
		
	}
	
	void printMoneyExRate() {
		System.out.println("$1 = 135");
		System.out.println("1 yen = 10");
		System.out.println("1 KDD = 16");
	}

}
