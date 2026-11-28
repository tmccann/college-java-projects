package glencaldyPackage;

abstract class User {
	//fields
	String userID;
	String firstName;
	String surname;
	String password;
	
	public User(String userID, String name,String surname, String password) {
		this.userID = userID;
		this.firstName = name;
		this.surname = surname;
		this.password = password;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	
	public String getsurname() {
		return password;
	}
	
	
	public boolean validatePassword(String typedPassword) {
		
		return typedPassword.equals(password);
	}
	
	 public abstract String getUserType();
		
	 public abstract boolean canReserve();
	 
	 public abstract boolean isAdmin();

	
}