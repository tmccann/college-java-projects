package glencaldyPackage;

import java.util.HashMap;

public class UserRegister {

	HashMap<String, User> users;

	public UserRegister() {

		users = new HashMap<String, User>();

	}

	public void addUser(String userID, String name, String surname) {
		User newUser = new User(name, surname);
		users.put(userID, newUser);
	}

	public User findUser(String userID) {
		User user = users.get(userID);
		return user;
	}

}
