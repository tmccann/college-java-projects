package serialisationDemoPackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.TreeMap;

public class UserStore {
	
	//class variables
	TreeMap<String, User> users;
	
	
	public UserStore () {
		//tree map to store users 
		// unlike a HashMap, a TreeMap keeps its items sorted by key (the user ID)
		
		users = new TreeMap<String, User>();
	}
	
	
	public void addUsers() {
		users.put("U001", new User("Alice Brown", "pass123"));
		users.put("U002", new User("James Wilson", "letmein"));
		users.put("U003", new User("Sarah Campbell", "qwerty"));
		users.put("U004", new User("David Murray", "football"));
		users.put("U005", new User("Emma Stewart", "sunshine"));
	}
	
	
	
	//save users to file
	public void saveSerialized() {

		try {
			FileOutputStream fileOut = new FileOutputStream("users.ser");
			ObjectOutputStream objOut = new ObjectOutputStream(fileOut);

			objOut.writeObject(users);
			objOut.close();
			fileOut.close();
			System.out.println("users saved");

		} catch (IOException e1) {

			e1.printStackTrace();
		}
	}
	
	
	//load users from file 
	public void loadSerialized() {

		try {
			FileInputStream fileIn = new FileInputStream("users.ser");
			ObjectInputStream objIn = new ObjectInputStream(fileIn);

			users = (TreeMap<String, User>) objIn.readObject();

			objIn.close();
			fileIn.close();

		} catch (FileNotFoundException e) {
			System.out.println("No saved file yet, starting with an empty register");
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public String toString() {
		String result = "";

		for (String id : users.keySet()) {
			User u = users.get(id);
			result += id + ": " + u.getFirstName() + " " + u.getPassword() + "\n";
		}

		return result;
	}
}

