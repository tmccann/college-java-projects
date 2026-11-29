package glencaldyPackage;

//controls the flow of the application.
//The conductor of operations within the application. coordinates everything but doesn't do the work
public class Controller {

	// Objects the controller uses
	private UserRegister register;
	private UserIO userIO;

	// current state of session
	private User currentUser;
	private String currentChoice;
	private boolean login;
	private boolean running;

	public Controller() {
		register = new UserRegister();
		userIO = new UserIO();
		login = false;
		running = true;
	}

	// start initiate code
	public void start() {
		register.addMember("tommy", "mccann","test123");
		register.addStaff("john","doe", "test234");
		
		
		while(running) {
			while (!login && running) {
				login();
			}
			menu();
		}
		System.out.println("Goodbye");
	
	}

	// menu
	private void menu() {
		//use while loop so menu persists when logged in
		while (login) {
			currentChoice = userIO.showMenu();

			switch (currentChoice) {
			//1 search catalogue
			case "1":
				searchCatalogue();
				break;
			case "2":
				System.out.println("Reserve Item");
				break;
			
			case "3":
				System.out.println("Change Password");
				break;
			//2 reserve item
		
			case "8":
				System.out.println("Admin Menu");
				break;
			//3 log out
			case "9":
				logout();
				break;
			case "x":
				logout();
				running = false;
				break;
			//default anything else
			default:
				System.out.println("Invalid Choice");

			}
		}
		
		
	}
	
	// Method to log in
	private void login() {
		// ask user to input id and password
		String userID = userIO.getLoginInput("userID");
		String password = userIO.getLoginInput("password");
		// ask register to find user
		currentUser = register.findUser(userID);
		// if passwords matches users stored details
		if (currentUser != null) {
			login = currentUser.validatePassword(password);
		}
		// if userId or password do not match stored display invalid message
		if (login) {
			System.out.println("welcome " + currentUser.getFirstName());
			userIO.createMenu(currentUser);
			// else if they match
		} else {
			System.out.println("invalid details");
		}

	}

	// logout
	private void logout() {
		currentUser = null;
		login = false;
	}
	
	//search catalogue
	private void searchCatalogue() {
		System.out.println("search catalogue method");
	}
	


}