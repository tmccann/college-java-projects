package glencaldy2Package;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.TreeMap;

public class DataStore {

	public DataStore() {

	}

	// load

	public void saveUsers(TreeMap<String, User> users) {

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

	// load users from file
	public TreeMap<String, User> loadUsers() {
		TreeMap<String, User> users = new TreeMap<String, User>();
		try {
			FileInputStream fileIn = new FileInputStream("users.ser");
			ObjectInputStream objIn = new ObjectInputStream(fileIn);

			users = (TreeMap<String, User>) objIn.readObject();

			objIn.close();
			fileIn.close();
			return users;

		} catch (FileNotFoundException e) {
			System.out.println("No saved file yet, starting with an empty register");
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		return users;

	}

}
