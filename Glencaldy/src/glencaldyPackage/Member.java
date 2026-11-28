package glencaldyPackage;

public class Member extends User {

	public Member(String userID, String name, String surname, String password) {
		super(userID, name, surname, password);
	}
	
	@Override
	public String getUserType() {
		
		return "member";
	}
	
	@Override
	public boolean canReserve() {
		return false;
	}
	
	@Override
	public boolean isAdmin() {
		return false;
	}

}
