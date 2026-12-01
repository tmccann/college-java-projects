package glencaldyPackage;

//For Test purposes only 
public class TestData {

	public static void loadUsers(UserRegister register) {
		// test users hard coded
		register.addMember("tommy", "mccann", "test123");
		register.addStaff("john", "doe", "test234");
	}

	public static void loadMedia(Catalogue catalogue) {

		// test books hard coded
		catalogue.addBook("Learning Java", "Pearson", 2500);
		catalogue.addBook("Java for Beginners", "O'Reilly", 1999);
		catalogue.addBook("Gardening Basics", "Collins", 1200);
		// test videos hard coded
		catalogue.addVideo("Basic Electronics", "BBC", 899);
		catalogue.addVideo("The Java Story", "Warner", 1050);
		catalogue.addVideo("Space Explorers", "Universal", 1500);

	}

}
