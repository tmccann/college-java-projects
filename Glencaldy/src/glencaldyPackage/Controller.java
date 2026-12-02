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

	// current state of session
	private User currentUser;
	private boolean loggedIn;
	private boolean running;
	private SessionRecord currentSession;
	// menu options
	private LinkedHashMap<String, String> userMenu;

	// constructor
	public Controller() {
		// create the objects controller works with
		userIO = new UserIO();
		register = new UserRegister();
		catalogue = new Catalogue();
		sessionLog = new SessionLog();
		reservationLog = new ReservationLog();

		// Starting state: nobody logged in, program running
		loggedIn = false;
		running = true;

		// menu is populated at login to match user type
		userMenu = new LinkedHashMap<String, String>();

		// TEST ONLY: remove when loading from file
		TestData.loadUsers(register);
		TestData.loadMedia(catalogue);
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
		// Always ask for the password, even if the user ID isn't found.
		// Saying "user not found" would let someone work out which IDs exist,
		// so both cases get the same "invalid details" message.
		if (foundUser != null) {
			loggedIn = foundUser.validatePassword(password);
		}
		// if userId or password do not match stored display invalid message
		if (loggedIn) {
			currentSession = sessionLog.addSession(currentUser);
			currentUser = foundUser;
			buildUserMenu();
			userIO.showMessage("welcome " + currentUser.getFirstName());;
			// else if they match
		} else {
			userIO.showMessage("invalid details");
		}

	}

	// logout
	private void logout() {
		currentUser = null;
		loggedIn = false;
	}

	private void buildUserMenu() {
		// create new menu when user changes
		userMenu.clear();

		if (currentUser.canReserve()) {
			userMenu.put("1", "Search and Reserve Items");
		} else {
			userMenu.put("1", "Search Items");
		}
		userMenu.put("2", "Change Password");

		userMenu.put("9", "logout");
		userMenu.put("x", "Exit"); // for testing only
	}

	private String getMenuChoice() {

		String choice = userIO.getInput("Please select an option: ");
		while (userMenu.containsKey(choice) == false) {
			choice = userIO.getInput("Invalid choice please try again : ");

		}
		return choice;
	}

	private void handleChoice(String choice) {
		// use while loop so menu persists when logged in

		switch (choice) {
		// 1 search catalog
		case "1":
			searchCatalogue();
			break;
		case "2":
			userIO.showMessage("Change Password");
			break;
		// 2 reserve item

		case "8":
			userIO.showMessage("Admin Menu");
			break;
		// 3 log out
		case "9":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
			currentSession.setLogOutTime();
			break;
		case "x":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
			currentSession.setLogOutTime();
			running = false;
			break;
		// default anything else
		default:
			userIO.showMessage("Invalid Choice");

		}
	}

	// search catalogue
	private void searchCatalogue() {
		String searchTerm = userIO.getInput("Please insert a search term: ");
		ArrayList<Media> result = catalogue.searchMedia(searchTerm);
		LinkedHashMap<String, String> formattedResult = new LinkedHashMap<String, String>();
		int count = 0;
		boolean canReserve = currentUser.canReserve();
		// if results has length
		if (result.size() > 0) {
			for (Media item : result) {
				count++;
				String resultString = String.format("%-10s %-40s %s", item.getStockID(), item.getTitle(),
						item.getPublisher());
				formattedResult.put(String.valueOf(count), resultString);

			}
			userIO.showMenu(formattedResult);
			if (canReserve) {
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
		}else {
			userIO.showMessage("sorry " + selectedMedia.getTitle() + " is already rseserved");
		}

	}

}
