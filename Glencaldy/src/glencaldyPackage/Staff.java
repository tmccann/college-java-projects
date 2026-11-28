package glencaldyPackage;

public class Staff extends User {

	public Staff(String userID, String name, String surname, String password) {
		super(userID, name, surname, password);
	}
	
	@Override
	public String getUserType() {
		
		return "staff";
	}

}
