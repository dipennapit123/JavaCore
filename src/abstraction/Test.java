package abstraction;

public class Test {
	
	public static void main(String[] args) {
		CentralBank bank =new NMBBank();
		
		System.out.println("Bank Name "+bank.getBankName());
		System.out.println("Bank Name "+bank.getInterestRate());
		
		UserService us=new UserServiceImpl();
		us.addUser();
		us.deleteUser();
		us.print();
//		CommonService cs=new UserServiceImpl();
//		cs.print();
	}

}
