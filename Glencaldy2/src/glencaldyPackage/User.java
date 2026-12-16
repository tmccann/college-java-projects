
package glencaldyPackage;

import java.io.Serializable;

//abstract parent of all types of user holds the share fields(userID, firstName surname password and max borrow) never created on its own.
//only used to create staff or member 
public abstract class User implements Serializable {

	private static final long serialVersionUID = 1L;


	private String userID;
	private String firstName;
	private String surname;
	private String password;
	private int maxBorrow;
	
	//fills the share from forms answers each child class adds its own
	protected User(String userID, String firstName, String surname, String password, int maxBorrow) {
		this.userID = userID;
		this.firstName = firstName;
		this.surname = surname;
		this.password = password;
		this.maxBorrow = maxBorrow;

	}

	public String getUserID() {
		return userID;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getSurname() {
		return surname;
	}

	public int getMaxBorrow() {
		return maxBorrow;
	}

	//password is not accessible an only ever answers true or false for security reasons
	public boolean validatePassword(String typedPassword) {

		return typedPassword.equals(password);
	}
	
	public void changePassword(String typedPassword) {
		this.password = typedPassword;
	}
	
	
	
	public boolean canReserve() {
		if(getMaxBorrow() > 0) {
			return true;
		}
		return false;
	}
	
	//used to identify casual user 
	public boolean canBorrow() {
		if(getMaxBorrow() > 0) {
			return true;
		}
		return false;
	}	

	public abstract String getUserType();


	public abstract boolean isAdmin();

	//builds the shared part of the display line each child fills in its own fields
	@Override
	public String toString() {

		return userID + " ] " + firstName + " | " + surname + " | " + maxBorrow + " | ";

	}

}