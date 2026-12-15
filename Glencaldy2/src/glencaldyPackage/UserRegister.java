package glencaldyPackage;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.TreeMap;

//implement serializable to enable saving 
public class UserRegister implements Serializable {

	private static final long serialVersionUID = 1L;
	// TreeMap used over HashMap as it returns entries in sorted key order,
	// so users are listed in ID order
	private TreeMap<String, User> users;

	public UserRegister() {

		users = new TreeMap<String, User>();

	}

	public void setUsers(TreeMap<String, User> users) {
		this.users = users;
	}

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

	private User  addUser(String userID, LinkedHashMap<String, String> answers, int maxBorrow) {
		User newUser = new Member(userID, maxBorrow, answers);
		users.put(userID, newUser);
		return newUser;
	}

	private User addUser(String userID, LinkedHashMap<String, String> answers, int maxBorrow, boolean isAdmin) {
		User newUser = new Staff(userID, isAdmin, answers, maxBorrow);
		users.put(userID, newUser);
		
		return newUser;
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

	// get users
	public TreeMap<String, User> getUsers() {
		return users;
	}
	
	public ArrayList<User> getAllUsers() {

		return new  ArrayList<User>(users.values());
	}

//	public String getAllUsersDetails() {
//		String data = "";
//		
//		//iterates over the tree handing over the object inside 
//		//in this case the user object 
//		for (User user : users.values()) {
//			//get userDetauls
//			data += user.getDetails() + "\n";
//		}
//		return data;
//	}

	@Override
	public String toString() {
		String output = "userRegister holds " + users.size() + " users:\n";
		output += "currently register users:\n";
		for (User user : users.values()) {
			output += user + "\n";
			;
		}
		return output;
	}
}