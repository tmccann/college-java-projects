package glencaldyPackage;

import java.util.LinkedHashMap;


//Add test data, uses the code own add method to insure that data is handled in the same way as adding manually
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
	private static LinkedHashMap<String, String> memberDetails(String first, String surname, String password,String dateOfBirth, String address, String town, String postcode, String telephone) {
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

	//adds users using the existing create method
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
	
	
	// builds a details map the same shape the form produces
	private static LinkedHashMap<String, String> mediaDetails(String title, String publisher, String costPrice) {
		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		map.put("title", title);
		map.put("publisher", publisher);
		map.put("costPrice", costPrice);
		return map;
	}


	// book details: the base media details plus the book form answers
	private static LinkedHashMap<String, String> bookDetails(String title, String publisher, String costPrice,String isbn,String author, String subjectArea,String numberOfPages) {
		LinkedHashMap<String, String> map = mediaDetails(title,publisher,costPrice);
		map.put("isbn",isbn);
		map.put("author", author);
		map.put("subjectArea", subjectArea);
		map.put("numberOfPages", numberOfPages);
		return map;
	}
	
	// journal details: the base media details plus the journal form answers
	private static LinkedHashMap<String, String> journalDetails(String title, String publisher, String costPrice,String issn,String issueNumber, String dateOfIssue,String subjectArea, String numberOfPages) {
		LinkedHashMap<String, String> map = mediaDetails(title,publisher,costPrice);
		map.put("issn",issn);
		map.put("issueNumber", issueNumber);
		map.put("dateOfIssue", dateOfIssue);
		map.put("subjectArea", subjectArea);
		map.put("numberOfPages", numberOfPages);

		return map;
	}
	 
	// video details: the base media details plus the video form answers
	private static LinkedHashMap<String, String> videoDetails(String title, String publisher, String costPrice,String runningTime,String videoFormat, String genre,String storageCaseType) {
		LinkedHashMap<String, String> map = mediaDetails(title,publisher,costPrice);
		map.put("runningTime",runningTime);
		map.put("videoFormat", videoFormat);
		map.put("genre",genre);
		map.put("storageCaseType",storageCaseType);

		return map;
	}
	
	// compact disc  details: the base media details plus the compactDidc form answers
	private static LinkedHashMap<String, String> compactDiskDetails(String title, String publisher, String costPrice,String runningTime,String cdType, String numberOfTracks,String artist, String storageCaseType) {
		LinkedHashMap<String, String> map = mediaDetails(title,publisher,costPrice);
		map.put("runningTime",runningTime);
		map.put("cdType", cdType);
		map.put("numberOfTracks", numberOfTracks);
		map.put("artist", artist);
		map.put("storageCaseType", storageCaseType);

		return map;
	}
	
	
	
	//adds loan using the existing create method
	public static void loadMedia(Catalogue catalogue) {
		//books
											
		catalogue.createMedia("book",bookDetails("java for beginners","fife press","14.99","978-1-23456-789-0","alan reid","computing","320"));
		catalogue.createMedia("book", bookDetails("gardening through the seasons","kingdom books","22.50","978-0-98765-432-1","morag stewart","horticulture","184"));
		catalogue.createMedia("book", bookDetails("a history of fife","east neuk publishing","18.50","978-1-11111-222-3","james laing","history","410"));
		
		//journals 
		catalogue.createMedia("journal", journalDetails("computing today","techmedia","6.50","1234-5678","42","01/11/2026","computing","96"));
		catalogue.createMedia("journal", journalDetails("scottish history review","heritage press","8.00","2345-6789","17","15/09/2026","history","120"));
		catalogue.createMedia("journal", journalDetails("fife living monthly","wellbeing media","4.50","3456-7890","88","01/12/2026","health","64"));
		
		//videos	              
		catalogue.createMedia("video", videoDetails("wildlife of scotland","highland films","12.99","95","dvd","documentary","standard case"));
		catalogue.createMedia("video", videoDetails("learn to cook","kitchen tv","9.99","120","blu-ray","education","standard case"));
		catalogue.createMedia("video", videoDetails("the long road north","glen pictures","14.99","108","dvd","drama","slim case"));
		
		//cd's
		catalogue.createMedia("cd", compactDiskDetails("fife ceilidh nights","thistle records","9.99","58","audio","14","the fife fiddlers","jewel case"));
		catalogue.createMedia("cd", compactDiskDetails("french for travellers","language labs","15.99","72","audio book","20","marie dubois","double jewel case"));
		catalogue.createMedia("cd", compactDiskDetails("piano relaxation","calm sounds","7.99","61","audio","12","ewan murray","slim case"));
		
	}
	
	// loans: open, returned. 5 loans in total 
	public static void loadLoans(LoanLog loanLog, UserRegister register, Catalogue catalogue) {
		
		//full member and staff an extra to confirm open loans on user only show the current users loans no cross over
	    User sarah = register.findUser("U005");   // full member
	    User fiona = register.findUser("U006");   // full member
	    User john  = register.findUser("U002");   // staff

	    
	    loanLog.addLoan(sarah, catalogue.findMedia("S00001"));
	    loanLog.addLoan(sarah, catalogue.findMedia("S00004"));
	    LoanRecord returned = loanLog.addLoan(sarah, catalogue.findMedia("S00007"));
	    returned.setReturnDate();      

	    loanLog.addLoan(fiona, catalogue.findMedia("S00010")); 
	    loanLog.addLoan(john, catalogue.findMedia("S00002"));
	}

	// past logins, so login history has more than the current session
	public static void loadSessions(SessionLog sessionLog, UserRegister register) {
	    User sarah = register.findUser("U005");
	    User fiona = register.findUser("U006");

	    sessionLog.addSession(sarah).setLogOutTime();
	    sessionLog.addSession(sarah).setLogOutTime();
	    sessionLog.addSession(fiona).setLogOutTime();
	}

	// reservations: one free item, one item that's out on loan
	public static void loadReservations(ReservationLog reservationLog, UserRegister register, Catalogue catalogue) {
	    User fiona = register.findUser("U006");
	    User david = register.findUser("U007");

	    reservationLog.addReservation(fiona, catalogue.findMedia("S00003"));
	    reservationLog.addReservation(david, catalogue.findMedia("S00010"));  
	}
	
}