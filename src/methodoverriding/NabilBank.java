package methodoverriding;

public class NabilBank extends CentralBank {
	@Override
	String getBankName() {
		// TODO Auto-generated method stub
		return "Nabil Bank";
	}
	
	@Override
	int getInterestRate() {
		// TODO Auto-generated method stub
		return 20;
	}
	

}
