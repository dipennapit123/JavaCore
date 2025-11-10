package abstraction;

public class UserServiceImpl implements UserService,CommonService {

	@Override
	public void addUser() {
		// TODO Auto-generated method stub
		System.out.println("added success");

	}

	@Override
	public void deleteUser() {
		// TODO Auto-generated method stub
		System.out.println("deleted success");
	}

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("...printing");
	}

}
