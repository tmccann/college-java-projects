package glencaldyPackage;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.TreeMap;

//holds ever user type and only place new ones can be created
public class UserRegister implements Serializable {

	private static final long serialVersionUID = 1L;
	// TreeMap used over HashMap as it returns entries in sorted key order,
	// so users are listed in ID order
	private TreeMap<String, User> users;

// starts with an empty register ready for users to be added
	public UserRegister() {

		users = new TreeMap<String, User>();

	}

	 // builds the right type of user using the admin key to identify staff
    // stores it and returns it so controller can use it 
	public  User createUser(LinkedHashMap<String, String> answers, int maxBorrow) {
		String userID = generateID();
		User addedUser;
		if (answers.containsKey("isAdmin")) {
			boolean isAdmin = answers.get("isAdmin").equals("yes");

			addedUser = addUser(userID, answers, maxBorrow, isAdmin);
		} else {
			addedUser = addUser(userID, answers, maxBorrow);
		}
		
		return addedUser;
	}

// creates a member and stores it in the register
	private User  addUser(String userID, LinkedHashMap<String, String> answers, int maxBorrow) {
		User newUser = new Member(userID, maxBorrow, answers);
		users.put(userID, newUser);
		return newUser;
	}

// creates a staff user and stores it in the register
	private User addUser(String userID, LinkedHashMap<String, String> answers, int maxBorrow, boolean isAdmin) {
		User newUser = new Staff(userID, isAdmin, answers, maxBorrow);
		users.put(userID, newUser);
		
		return newUser;
	}

// searches for a user by ID and returns null if they are not found
	public User findUser(String userID) {
		User user = users.get(userID);
		return user;
	}

	//generates an unique id using the size of users map + 1 as nothing is deleted this is safe
	private String generateID() {

		String userID = "U" + String.format("%03d", users.size() + 1);

		return userID;

	}
	
// returns all users as a list so the register itself cannot be changed
	public ArrayList<User> getAllUsers() {

		return new  ArrayList<User>(users.values());
	}

	@Override
	public String toString() {
		String output = "userRegister holds " + users.size() + " users:\n";
		output += "currently register users:\n";
		for (User user : users.values()) {
			output += user + "\n";
		}
		return output;
	}
}