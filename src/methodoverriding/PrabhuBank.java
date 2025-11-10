package methodoverriding;

public class PrabhuBank extends CentralBank {
	@Override
	String getBankName() {
		// TODO Auto-generated method stub
		return "Prabhu Bank";
	}
	@Override
	int getInterestRate() {
		// TODO Auto-generated method stub
		return 15;
	}

}
