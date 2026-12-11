package glencaldyPackage;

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

	// member details: the base details plus the member form answers
	private static LinkedHashMap<String, String> memberDetails(String first, String surname, String password,
			String dateOfBirth, String address, String town, String postcode, String telephone) {
		LinkedHashMap<String, String> map = details(first, surname, password); 
		map.put("dateOfBirth", dateOfBirth);
		map.put("address", address);
		map.put("town", town);
		map.put("postcode", postcode);
		map.put("telephone", telephone);
		return map;
	}

	// staff details: the base details plus the staff form answers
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
		// admin
		register.createUser(staffDetails("tommy", "mccann", "admin001", "S001", "tommy.mccann@glencaldy.ac.uk", "2201", "yes"), 6);

		// staff
		register.createUser(staffDetails("john", "doe", "staff002", "S002", "john.doe@glencaldy.ac.uk", "2202", "no"), 6);
		register.createUser(staffDetails("priya", "shah", "staff003", "S003", "priya.shah@glencaldy.ac.uk", "2203", "no"), 6);
		register.createUser(staffDetails("callum", "reid", "staff004", "S004", "callum.reid@glencaldy.ac.uk", "2204", "no"), 6);

		// full members
		register.createUser(memberDetails("sarah", "mcleod", "full005", "14/03/1972", "12 mill road", "kirkcaldy", "ky11aa", "01632960001"), 4);
		register.createUser(memberDetails("fiona", "grant", "full006", "02/11/1990", "8 station lane", "glenrothes", "ky72bb", "01632960002"), 4);
		register.createUser(memberDetails("david", "kerr", "full007", "27/06/1985", "45 harbour view", "leven", "ky83cc", "01632960003"), 4);

		// casual members
		register.createUser(memberDetails("casey", "brown", "casual008", "09/09/2001", "3 park crescent", "dunfermline", "ky114dd", "01632960004"), 0);
		register.createUser(memberDetails("ruth", "wallace", "casual009", "30/01/1968", "21 church street", "cupar", "ky155ee", "01632960005"), 0);
		register.createUser(memberDetails("liam", "ferguson", "casual010", "18/05/1999", "6 beach road", "burntisland", "ky36ff", "01632960006"), 0);
	}
}