package glencaldyPackage;

import java.util.TreeMap;

public class UserRegister {

	// TreeMap used over has as it keeps the list order in tack
	private TreeMap<String, User> users;
	private String userID;

	public UserRegister() {

		users = new TreeMap<String, User>();

	}

	public void addMember(String firstName, String surname, String password) {
		String userID = generateID();
		// generate a unique ID for a new user
		User newUser = new Member(userID, firstName, surname, password);
		users.put(userID, newUser);
	}
	
	public void addStaff(String firstName, String surname, String password) {
		userID = generateID();
		// generate a unique ID for a new user
		User newUser = new Staff(userID, firstName, surname, password);
		users.put(userID, newUser);
	}


	public User findUser(String userID) {
		User user = users.get(userID);
		return user;
	}

	// generate ID private method as only used by UserRegister
	private String generateID() {

		String userID = "T" + String.format("%03d", users.size() + 1);

		return userID;

	}
	
	public String getUserID() {
		
		return userID;
	}

	

}
