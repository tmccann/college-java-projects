package glencaldyPackage;

import java.util.LinkedHashMap;

//controls the flow of the application.
//The conductor of operations within the application. coordinates everything but doesn't do the work
public class Controller {

	// Objects the controller uses
	private UserRegister register;
	private UserIO userIO;
	private Catalogue catalogue;
	private ReservationLog reservationLog;

	// current state of session
	private User currentUser;
	private boolean loggedIn;
	private boolean running;
	// menu options
	private LinkedHashMap<String, String> userMenu;

	// constructor
	public Controller() {

		// create the objects controller works with
		userIO = new UserIO();
		register = new UserRegister();

		// Starting state: nobody logged in, program running
		loggedIn = false;
		running = true;

		// menu is populated at login to match user type
		userMenu = new LinkedHashMap<String, String>();

		// TEST ONLY: remove when loading from file
		TestData.loadUsers(register);

	}

	// Start
	// start initiate code
	public void start() {
		while (running) {
			while (!loggedIn && running) {
				login();
				
			}
			userIO.showMenu(userMenu);
			String usersChoice = getMenuChoice();
			handleChoice(usersChoice);
			

		}

	}

	// log in
	private void login() {
		// ask user to input id and password
		String userID = userIO.getInput("Please input you userID");
		String password = userIO.getInput("please input your password");
		// ask register to find user
		User foundUser = register.findUser(userID);
		// if passwords matches users stored details
		if (foundUser != null) {
			loggedIn = foundUser.validatePassword(password);
		}
		// if userId or password do not match stored display invalid message
		if (loggedIn) {
			currentUser=foundUser;
			buildUserMenu();
			System.out.println("welcome " + currentUser.getFirstName());
			// else if they match
		} else {
			System.out.println("invalid details");
		}

	}

	// logout
	private void logout() {
		currentUser = null;
		loggedIn= false;
	}

	private void buildUserMenu() {
		// create new menu when user changes
		userMenu.clear();
	
		if (currentUser.canReserve()) {
			userMenu.put("1", "Search and Reserve Items");
		}else {
			userMenu.put("1", "Search Items");
		}
		userMenu.put("2", "Change Password");

		userMenu.put("9", "logout");
		userMenu.put("x", "Exit"); // for testing only
	}
	
	private String getMenuChoice() {
		
		String choice = userIO.getInput("Please select an option: ");
		while(userMenu.containsKey(choice) == false) {
			choice = userIO.getInput("Invalid choice please try again : ");
			
		}
		return choice;
	}

	private void handleChoice(String choice) {
		// use while loop so menu persists when logged in
	

			switch (choice) {
			// 1 search catalogue
			case "1":
				System.out.println("search catalogue");
				break;
			case "2":
				System.out.println("Change Password");
				break;
			// 2 reserve item

			case "8":
				System.out.println("Admin Menu");
				break;
			// 3 log out
			case "9":
				userIO.showMessage("Thank you for using Glencaldy Library");
				logout();
				break;
			case "x":
				userIO.showMessage("Thank you for using Glencaldy Library");
				logout();
				running = false;
				break;
			// default anything else
			default:
				System.out.println("Invalid Choice");

		}
	}

}