package methodoverriding;

public class LaxmiBank extends CentralBank{
	@Override
	String getBankName() {
		// TODO Auto-generated method stub
		return super.getBankName();
	}
	@Override
	int getInterestRate() {
		// TODO Auto-generated method stub
		return 10;
	}

}
