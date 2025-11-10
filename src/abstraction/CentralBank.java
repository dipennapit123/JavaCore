package abstraction;

abstract class CentralBank {
	abstract String getBankName();
	abstract int getInterestRate();
	
	void printMoneyExRate() {
		System.out.println("$1 = 135");
		System.out.println("1 yen = 10");
		System.out.println("1 KDD = 16");
	}
}
