package glencaldyPackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

//controls the flow of the application.
//The conductor of operations within the application. coordinates everything but doesn't do the work
public class Controller {

	// Objects the controller uses
	private UserRegister register;
	private UserIO userIO;
	private Catalogue catalogue;

	private SessionLog sessionLog;
	private ReservationLog reservationLog;
	private Menu menu;

	// current state of session
	private User currentUser;
	private boolean loggedIn;
	private boolean running;
	private SessionRecord currentSession;
	// menu options stored in linked hashMap so they show in the order they are

	// constructor
	public Controller() {
		// create the objects controller works with

		userIO = new UserIO();
		register = new UserRegister();
		catalogue = new Catalogue();
		sessionLog = new SessionLog();
		reservationLog = new ReservationLog();
		menu = new Menu();

		// Starting state: nobody logged in, program running
		loggedIn = false;
		running = true;

		// TEST ONLY: remove when loading from file
		TestData.loadUsers(register);
		TestData.loadMedia(catalogue);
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

	// ********************* Log In / Log Out ********************************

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
			menu.buildUserMenu(currentUser.canReserve());
			// create and store session log for users session
			currentSession = sessionLog.addSession(currentUser);
			// display welcome message
			userIO.showMessage("Welcome to Glencaldy library " + currentUser.getFirstName());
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
		// if user or password are incorrect return null
		return null;

	}

	// logout user and close session
	private void logout() {
		// to do close Session
		// remove user
		currentUser = null;
		// set logged out to false
		loggedIn = false;
	}

	// *********************Menu ********************************
	// build menu depending on user type

	/** coordinate menu interactions: show menu, get choice and run choice */

	private void menuInteraction() {
		// display menu
		userIO.showMenu(menu.getUserMenu());
		// get valid choice from user
		String menuChoice = getMenuChoice();
		// run users choice
		handleChoice(menuChoice);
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

	// holds and calls all methods for all users
	private void handleChoice(String choice) {

		switch (choice) {
		// 1 search catalog and reserve if the user is allowed
		case "1":
			searchCatalogue();
			break;

		// TODO change password
		// change password
		case "2":
			changePassword();
			break;

		// TODO Admin menu
		case "8":

			userIO.showMessage("Admin Menu");
			break;
		// 9 log out
		// TODO move into single method
		case "9":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
			currentSession.setLogOutTime();
			break;
		// TODO REMOVE WHEN APPLOCATION COMPLETE
		case "x":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
			currentSession.setLogOutTime();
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

	// search catalogue
	private void searchCatalogue() {
		String searchTerm = userIO.getInput("Please insert a search term: ");
		// get search results as array from catalogue
		ArrayList<Media> result = catalogue.searchMedia(searchTerm);
		// convert to linkedHashMap to suit userIO accepted format
		LinkedHashMap<String, String> formattedResult = new LinkedHashMap<String, String>();
		int count = 0;
		// if results has length
		if (result.size() > 0) {
			for (Media item : result) {
				count++;
				String resultString = String.format("%-10s %-40s %s", item.getStockID(), item.getTitle(),
						item.getPublisher());
				formattedResult.put(String.valueOf(count), resultString);
				
			}
			userIO.showMenu(formattedResult);
			if (currentUser.canReserve()) {
				userIO.showMenu(formattedResult);
				String userSelection = userIO.getInput("Enter the item number you wish to reserve");

				while (formattedResult.containsKey(userSelection) == false) {
					userSelection = userIO.getInput("please select a valid number");
				}
				int userSelectInt = Integer.parseInt(userSelection) - 1;
				Media selectedMedia = result.get(userSelectInt);
				reserveItem(selectedMedia);
			}

		} else {
			userIO.showMessage("No items found for " + searchTerm);

		}

	}

	private void reserveItem(Media selectedMedia) {

		if (reservationLog.isReserved(selectedMedia) == false) {
			ReservationRecord record = reservationLog.addReservation(currentUser, selectedMedia);
			userIO.showMessage(selectedMedia.getTitle() + " has been reserved.");
			userIO.showMessage("Your reservation number is: " + record.getReservationID());
		} else {
			userIO.showMessage("sorry " + selectedMedia.getTitle() + " is already rseserved");
		}

	}

	private void changePassword() {
		// ask for current password
		// confirm it matches store password
		// ask for
	}

}
