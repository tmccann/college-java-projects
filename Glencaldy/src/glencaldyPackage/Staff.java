package glencaldyPackage;

public class Staff extends User {

	public Staff(String userID, String name, String surname, String password) {
		super(userID, name, surname, password);
	}
	
	@Override
	public String getUserType() {
		
		return "staff";
	}
	
	@Override
	public boolean canReserve() {
		return true;
	}
	
	@Override
	public boolean isAdmin() {
		return true;
	}

}
