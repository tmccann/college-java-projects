package glencaldy2Package;

import java.util.LinkedHashMap;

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
	public boolean canReserve() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isAdmin() {
		System.out.println("object asksed if admin:" + isAdmin);
		if (isAdmin) {
			return true;
		}
		return false;
	}

	@Override
	public String getDetails() {
		return "Staff[" + super.getDetails() + staffID + " | " + staffEmail + " | " + internalExtention + " | " + isAdmin;
	}

}
