package glencaldy2Package;

import java.util.LinkedHashMap;

//For Test purposes only 
public class TestData {

	// builds a details map the same shape the form produces
	private static LinkedHashMap<String, String> details(String first, String surname, String password) {
	    LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
	    map.put("firstName", first);
	    map.put("surname", surname);
	    map.put("password", password);
	    return map;
	}
	
	private static LinkedHashMap<String, String> staffDetails(String first, String surname, String password,
	        String staffID, String email, String extension, String isAdmin) {
	    LinkedHashMap<String, String> map = details(first, surname, password);
	    map.put("staffID", staffID);
	    map.put("staffEmail", email);
	    map.put("internalExtention", extension);
	    map.put("isAdmin", isAdmin);
	    return map;
	}

	public static void loadUsers(UserRegister register) {
		register.createUser(staffDetails("tommy", "mccann", "test111", "S001", "tommy@glencaldy.ac.uk", "2214", "yes"), 6);

	    // staff still use the old method until Staff is converted
	   
	}
}

