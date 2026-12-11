package glencaldy2Package;

import java.util.LinkedHashMap;

//controls the flow of the application.
//The conductor of operations within the application. coordinates everything but doesn't do the work

public class Controller {

	// Objects the controller uses
	private UserRegister register;
	private User currentUser;
	private Menu menu;
	private UserIO userIO;
	private Form form;
	private DataStore dataStore;

	// current state of session
	private boolean loggedIn;
	private boolean running;

	public Controller() {

		register = new UserRegister();
		menu = new Menu();
		userIO = new UserIO();
		form = new Form(userIO);
		dataStore = new DataStore();

		// initial values
		running = true;
		loggedIn = false;
		register.setUsers(dataStore.loadUsers());
		userIO.showMessage(register.getAllUsersDetails());
//		TestData.loadUsers(register);

	}

	// loadUser from file
	private void saveUsers() {
		dataStore.saveUsers(register.getUsers());
		
	}

	// Start the main loop that keeps program running
	public void start() {
		while (running) {
			// returns the program to login screen when user logs out
			while (!loggedIn && running) {
				// handles login process
				login();

			}
			menuInteraction();
		}
	}

	/** coordinate login process including build the appropriate menu */

	private void login() {
		// validate and store user
		currentUser = validateUser();
		if (currentUser == null) {
			userIO.showMessage("invalid details");
		} else {

			// set logged in to true to exit login loop
			loggedIn = true;
			// build user menu
			boolean canReserve = currentUser.canReserve();
			boolean isAdmin = currentUser.isAdmin();
			menu.buildOptionsMenu(canReserve, isAdmin);
			System.out.println("user details:" + currentUser.getDetails());
			;
			// create and store session log for users session
//			currentSession = sessionLog.addSession(currentUser);
			// display welcome message
			userIO.showMessage("Welcome to Glencaldy library " + currentUser.getFirstName());
			userIO.showMessage("Select one of the following options");
		}
	}

	// get users details and validate with stored records
	private User validateUser() {
		// ask user to input userID and password
		String userInputID = userIO.getInput("Please enter your userID: ");
		String userInputPassword = userIO.getInput("Please input your password: ");

		// search register using inputUserID returns null or User.
		User foundUser = register.findUser(userInputID);

		// if user found and password matches, return user
		if (foundUser != null && foundUser.validatePassword(userInputPassword)) {
			return foundUser;
		}
		return null;

	}

	// logout user and close session
	private void logout() {
		// to do close Session
		// remove user
		currentUser = null;
		// set loggedIN to false
		loggedIn = false;

		
	}

	private void menuInteraction() {
		// display menu
		userIO.showMenu(menu.getOptions());
		String currentMenu = menu.getCurrentMenuType();
		// get valid choice from user
		String menuChoice = getMenuChoice();
		// run users choice

		switch (currentMenu) {

		case "userOptionsMenu":
			handleChoice(menuChoice);
			break;

		case "manageUsers":
			handleUserManagerChoice(menuChoice);
			break;

		case "userType":
			handleUseTypeChoice(menuChoice);
			break;

		default:
			System.out.println("No switch for menu type: " + currentMenu);
			break;
		}

	}
	
	
	//retrieves the correct from by type and handles all details 
	private void addUser(String formType, int maxBorrow) {
		// get required details from form passing in account type 
		LinkedHashMap<String, String> answers = form.getDetails(formType);
		// create the user passing formDetails and max borrow value 
		register.createUser(answers, maxBorrow);
		saveUsers();
		menu.returnToMainMenu();
	}

	// gets user input validates and returns the value
	private String getMenuChoice() {
		// ask user to input there choice
		String choice = userIO.getInput("Please select an option: ");
		// loop persists until valid choice is made using the menu keys to validate
		while (!menu.menuHasKey(choice)) {
			choice = userIO.getInput("Invalid choice please try again : ");

		}
		return choice;
	}

	// runs the action for the chosen option
	private void handleChoice(String choice) {

		switch (choice) {
		// 1 search catalog and reserve if the user is allowed
		case "1":
			userIO.showMessage(currentUser.getUserType());
			break;

		// TODO change password
		// change password
		case "2":
			userIO.showMessage("password selected");
			break;
		case "7":

			menu.buildNumberedMenu("ManageUsers");
			break;

		case "8":
			break;
		// 9 log out
		// TODO move into single method
		case "9":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
			
			break;
		// TODO REMOVE WHEN APPLICATION COMPLETE
		case "x":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
//			currentSession.setLogOutTime();
			running = false;
			break;
		// default anything else
		// ************** should never run as validation is done before value reaches
		// switch ********************
		// ************* safety net only********************
		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	// runs the action for the chosen option
	private void handleUserManagerChoice(String choice) {

		switch (choice) {

		case "1":

			menu.buildNumberedMenu("userType");
			break;

		// TODO change password
		// change password
		case "2":
			userIO.showMessage("record loan");
			break;
		case "3":

			userIO.showMessage("record return");
			break;

		case "4":
			userIO.showMessage(register.toString());

			break;
		// 9 log out
		// TODO move into single method
		case "5":
			menu.returnToMainMenu();
			// TODO will return to main menu

		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	private void handleUseTypeChoice(String choice) {

		switch (choice) {
		case "1":
			addUser("member", 0);
			break;

		case "2":
			addUser("member", 4);
			break;

		case "3":
			addUser("steff", 6);
			break;

		case "4":
			addUser("staff", 6);
			break;

		default:
			// do something
			break;
		}
	}

}
