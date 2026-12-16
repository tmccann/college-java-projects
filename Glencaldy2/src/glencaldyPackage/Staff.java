package glencaldyPackage;

import java.util.LinkedHashMap;

//a type of User for centre staff holds the attributes only a staff has and passes the shared ones up to User

public class Staff extends User {

	private static final long serialVersionUID = 1L;
	private boolean isAdmin;
	private String staffID;
	private String staffEmail;
	private String internalExtention;

	public Staff(String userID, boolean isAdmin, LinkedHashMap<String, String> answers, int maxBorrow) {
		super(userID, answers.get("firstName"), answers.get("surname"), answers.get("password"), maxBorrow);
		this.isAdmin = isAdmin;
		this.staffID = answers.get("staffID");
		this.staffEmail = answers.get("staffEmail");
		this.internalExtention = answers.get("internalExtention");
	}

	
	@Override
	public String getUserType() {
		if (isAdmin) {
			return "admin";
		}
		return "staff";
	}

	@Override
	public boolean isAdmin() {
		if (isAdmin) {
			return true;
		}
		return false;
	}
	
	//return string with its type, then users shared details, then the staff's own fields
	@Override 
	public String toString() {
		
		return  "[ " +  getUserType() + " " +  super.toString() + staffID + " | " + staffEmail + " | " + internalExtention + " | " + isAdmin;
	
	}

}