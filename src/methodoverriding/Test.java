package methodoverriding;

public class Test {
	public static void main(String[] args) {
		//static or early binding
		PrabhuBank pb=new PrabhuBank();
		
		System.out.println("Bank Name"+pb.getBankName());
		System.out.println("Interest Rate"+pb.getInterestRate());
		
		//up-casting or dynamic binding
		CentralBank bank=new LaxmiBank();
		printBankInfo(bank);
	}
	//dynamic or late binding of object
	//runtime polymorphism
	static void printBankInfo(CentralBank bank) {
		System.out.println("Bank Name"+bank.getBankName());
		System.out.println("Interest Rate"+bank.getInterestRate());
	}

}
