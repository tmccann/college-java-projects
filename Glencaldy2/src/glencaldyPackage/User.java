
package glencaldyPackage;

import java.io.Serializable;

public abstract class User implements Serializable {

	private static final long serialVersionUID = 1L;

	// fields
	private String userID;
	private String firstName;
	private String surname;
	private String password;
	private int maxBorrow;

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

	public String getsurname() {
		return surname;
	}

	public int getMaxBorrow() {
		return maxBorrow;
	}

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
	

	public boolean canBorrow() {
		if(getMaxBorrow() > 0) {
			return true;
		}
		return false;
	}	

	public abstract String getUserType();


	public abstract boolean isAdmin();

	public String getDetails() {

		return userID + " ] " + firstName + " | " + surname + " | " + maxBorrow + " | ";

	}

}