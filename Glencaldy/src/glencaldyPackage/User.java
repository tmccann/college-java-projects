package glencaldyPackage;

abstract class User {
	//fields
	private String userID;
	private String firstName;
	private String surname;
	private String password;
	
	public User(String userID, String name,String surname, String password) {
		this.userID = userID;
		this.firstName = name;
		this.surname = surname;
		this.password = password;
	}
	
	
	public String getUserID() {
		return userID;
	}
	public String getFirstName() {
		return firstName;
	}
	
	
	public String getsurname() {
		return surname;
	}
	
	
	public boolean validatePassword(String typedPassword) {
		
		return typedPassword.equals(password);
	}
	
	 public abstract String getUserType();
		
	 public abstract boolean canReserve();
	 
	 public abstract boolean isAdmin();

	
}