package glencaldyPackage;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;

//controls the flow of the application
//decides what happens next depending on user input and information received

// ===== fields and constructors =====
public class Controller {

	// reusable display formats
	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
	private static final String USER_LAYOUT = "%-6s %-12s %-12s %-8s";
	private static final String LOAN_LAYOUT = "%-10s %-35s %-12s %-12s %-12s";
	// Objects the controller uses
	private UserRegister register;
	private User currentUser;
	private Menu menu;
	private UserIO userIO;
	private Form form;
	private DataStore dataStore;
	private SessionLog sessionLog;
	private Catalogue catalogue;
	private ReservationLog reservationLog;
	private LoanLog loanLog;

	// current state of session
	private boolean loggedIn;
	private boolean running;
	private SessionRecord currentSession;

	public Controller() {

		// create objects the controller works with
		register = new UserRegister();
		menu = new Menu();
		userIO = new UserIO();
		form = new Form(userIO);
		dataStore = new DataStore();
		sessionLog = new SessionLog();
		catalogue = new Catalogue();
		reservationLog = new ReservationLog();
		loanLog = new LoanLog();

		// initial values
		running = true;
		loggedIn = false;
		register.setUsers(dataStore.loadUsers());
		if (register.getUsers().size() == 0) {
			userIO.showMessage("No user records found, loading default users");
			TestData.loadUsers(register);
			saveUsers();
		}
		TestData.loadMedia(catalogue);
		TestData.loadLoans(loanLog, register, catalogue);
		TestData.loadSessions(sessionLog, register);
		System.out.println(
				"-------------------------------List of persistent users for prototype only---------------------------------------------------");
		getAllUsers();
		System.out.println(
				"-----------------------------------------------------------------------------------------------------------------------------");
		
	}

//===== Main loop =====
	// The main loop that keeps program running
	public void start() {
		while (running) {
			// returns the program to login screen when user logs out
			while (!loggedIn && running) {
				// handles login process
				login();

			}

			handleCurrentMenu();
		}
	}

	private void handleCurrentMenu() {
		// get menu type
		String currentMenu = menu.getCurrentMenuType();
		// get menu title
		String title = menu.getMenuTitle(currentMenu);
		// show menu header
		userIO.showMessage("*********" + title + "*********");
		// display menu
		userIO.showMenu(menu.getOptions());

		// get valid choice from user
		String menuChoice = getMenuChoice();
		switch (currentMenu) {

		case "mainMenuOptions":

			handleMainMenuChoice(menuChoice);
			break;

		case "manageUsers":

			handleUserManagerChoice(menuChoice);
			break;

		case "userType":
			handleUserTypeChoice(menuChoice);
			break;

		case "manageStock":
			handleStockManagerChoice(menuChoice);
			break;

		case "stockType":
			handleStockTypeChoice(menuChoice);
			break;
		default:
			// fail return to main menu display message of which menu failed

			userIO.showMessage("something went wrong when trying to reach " + currentMenu);
			menu.returnToMainMenu();

		}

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

//===== Login  and logout =====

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
			String userType = currentUser.getUserType();
			menu.buildOptionsMenu(canReserve, isAdmin, userType);
			// create and store session log for users session
			currentSession = sessionLog.addSession(currentUser);
			// display welcome message
			userIO.showMessage("Welcome to Glencaldy library " + currentUser.getFirstName() + " ( "
					+ currentUser.getUserType() + " )");

		}
	}

	// logout user and close session
	private void logout() {
		// to do close Session
		// remove user
		currentUser = null;
		// set loggedIN to false
		loggedIn = false;
		currentSession.setLogOutTime();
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

//===== Menu handlers =====

	// runs the action for the chosen option
	private void handleMainMenuChoice(String choice) {

		switch (choice) {
		// 1 search catalog and reserve if the user is allowed
		case "1":
			searchAndResrve();
			break;

		case "2":
			changePassword();
			break;

		case "3":
			viewLoginHistory();
			break;
			
		case "4":
			viewLoanHistory();
			break;

		case "7":

			menu.buildNumberedMenu("manageUsers");
			break;

		case "8":
			menu.buildNumberedMenu("manageStock");
			break;

		case "9":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();

			break;
		// TODO REMOVE WHEN APPLICATION COMPLETE
		case "x":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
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

		case "2":
			recordLoan();
			break;
		case "3":

			returnItem();
			break;

		case "4":
			getAllUsers();
			break;

		case "5":
			menu.returnToMainMenu();
			break;

		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	// runs the action for the chosen option
	private void handleStockManagerChoice(String choice) {

		switch (choice) {

		case "1":
			// TODO add new Stock
			menu.buildNumberedMenu("stockType");
			break;
		case "2":
			editExistingStock();
			break;
		// TODO list all stock items
		case "3":
			listAllMedia();
			break;

		case "4":
			menu.returnToMainMenu();
			break;
		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	private void handleUserTypeChoice(String choice) {

		switch (choice) {
		case "1":
			addUser("member", 0);

			break;

		case "2":
			addUser("member", 4);
			break;

		case "3":
			addUser("staff", 6);
			break;

		case "4":
			addUser("staff", 6);
			break;

		default:
			// do something
		}
	}

	private void handleStockTypeChoice(String choice) {

		switch (choice) {
		case "1":
			addStock("book");

			break;

		case "2":
			addStock("journal");
			break;

		case "3":
			addStock("video");
			break;

		case "4":
			addStock("cd");
			break;

		default:
			// do something
		}
	}

//===== User functions =====

	// checks current password, then asks for new one twice, password is saved when
	// both match
	// a maximum of 3 attempts is given to avoid the user getting stuck in this task
	private void changePassword() {
		// ask for current password
		String typedPassword = userIO.getInput("Please input current password");
		// if current password doesn't match exit
		if (!currentUser.validatePassword(typedPassword)) {
			userIO.showMessage("Password not changed");
			return;
		}
		// Initialise count for 3 tries
		int count = 1;
		// prompt user for new password
		String typedPassword1 = userIO.getInput("Please input new password");
		// prompt to retype password
		String typedPasswod2 = userIO.getInput("Please re-enter new password");
		// Initialise count
		// give the user 3 attempts to get both matching and avoid getting stuck
		while (count < 3 && !typedPassword1.equals(typedPasswod2)) {
			// increment count
			count++;
			// prompt user for new password
			userIO.showMessage("Password do not match, please try again");
			// repeat prompt
			typedPassword1 = userIO.getInput("Please input new password");
			typedPasswod2 = userIO.getInput("Please re-enter new password");
		}
		if (typedPassword1.equals(typedPasswod2)) {
			// change the password
			currentUser.changePassword(typedPassword1);

			// display success message
			userIO.showMessage("Your password has beeen changed");
			// save changes
			saveUsers();
		} else {
			// display invalid message
			userIO.showMessage("Too many atempts password hasnt been changed");
		}

	}

	private void viewLoginHistory() {
		TreeMap<String, SessionRecord> usersSession = sessionLog.getAllUserSessions(currentUser);
//		// format time to show hours and minutes only
//		DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");
//		// format date
//		DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		// format string for better layout
		String layout = "%-15s %-15s %-8s\n";
		// display header that includes user id and first name
		userIO.showMessage("Login history for " + currentUser.getUserID() + " " + currentUser.getFirstName());
		// table header and store all record in a string
		String recordsString = String.format(layout, "Date", "login Time", "Logout Time");
		// iterate over each record getting login and out time
		for (SessionRecord record : usersSession.values()) {
//			String sessionID = record.getSessionID();
			String loginDate = record.getLogInDate().format(DATE_FORMAT);
			String loginTime = record.getLogInTime().format(TIME_FORMAT);
			LocalTime logOutTime = record.getLogOutTime();
			if (logOutTime == null) {
				recordsString += String.format(layout, loginDate, loginTime, "active");

			} else {

				recordsString += String.format(layout, loginDate, loginTime, logOutTime.format(TIME_FORMAT));
			}

		}
		userIO.showMessage(recordsString);
	}

	// search catalogue
	private void searchAndResrve() {
		// store result of search catalogue
		ArrayList<Media> result = searchcatalogue();
		// format result
		LinkedHashMap<String, String> formattedResult = formatSearchResult(result);
		if (result.size() == 0) {
			userIO.showMessage("No result found");
			return;
		}

		userIO.showMenu(formattedResult);
		// if user can reserve
		if (currentUser.canReserve()) {
			// ask use to select the number of the media they wish to reserve
			String userSelected = userIO.getInput("Enter the number of the item you wish to reserve");
			while (!formattedResult.containsKey(userSelected)) {
				userSelected = userIO.getInput("invalid selection please try again");
			}

			// parse to int and -1 so user selected number equals the index number
			int selectedIndex = Integer.parseInt(userSelected) - 1;
			Media selected = result.get(selectedIndex);
			reserveMedia(selected);

		} else {
			return;
		}

	}

	private void reserveMedia(Media selectedMedia) {
		String stockID = selectedMedia.getStockID();
		String title = selectedMedia.getTitle();
		if (reservationLog.isReserved(selectedMedia)) {
			userIO.showMessage("sorry " + stockID + " " + title + "is already reserved");
		} else {
			String message = "Reservation successful: " + title + " (" + stockID + "). Your reservation number is";
			ReservationRecord record = reservationLog.addReservation(currentUser, selectedMedia);
			message += record.getReservationID();
			userIO.showMessage(message);

		}

	}

	// TODO view load history
	private void viewLoanHistory() {
		ArrayList<LoanRecord> allLoans = loanLog.getAllLoans(currentUser);
		String result = String.format(LOAN_LAYOUT + "\n", "Loan ID", "Title", "Loaned", "Due", "Returned" );
		for(LoanRecord loan : allLoans) {
			String returned = loan.getReturnDate() == null ? "on loan" : loan.getReturnDate().format(DATE_FORMAT);
			result += String.format(LOAN_LAYOUT + "\n",loan.getLoanID(), loan.getMedia().getTitle(), loan.getStartDate().format(DATE_FORMAT), 
					loan.getDueDate().format(DATE_FORMAT), returned);
		}
		
		userIO.showMessage(result);
	}

	private ArrayList<Media> searchcatalogue() {
		// Ask for seach term
		String searchTerm = userIO.getInput("Please insert a search term: ");
		// store the results in an array(search in lowercase)
		ArrayList<Media> searchResult = catalogue.searchMedia(searchTerm.toLowerCase());
		return searchResult;
	}

	private LinkedHashMap<String, String> formatSearchResult(ArrayList<Media> result) {
		// create hashMap for passing to menu
		LinkedHashMap<String, String> menuFormat = new LinkedHashMap<String, String>();
		// use numbering for key
		int count = 1;
		// for each media in result
		for (Media media : result) {
			// check if item reserved
			String reserved = reservationLog.isReserved(media) ? "reserved" : "available";
			// extract id, title published and media type
			String resultString = String.format("%-8s %-40s %-40s %-10s %s", media.getStockID(), media.getTitle(),
					media.getPublisher(), media.getMediaType(), reserved);
			// put into hashmap using count as the idea
			menuFormat.put(String.valueOf(count), resultString);
			// increment count
			count++;
		}
		return menuFormat;
	}

//===== Admin: users =====

	// retrieves the correct from by type and handles all details
	private void addUser(String formType, int maxBorrow) {
		// get required details for form passing in form type
		LinkedHashMap<String, String> answers = form.selectForm(formType);
		// create the user passing formDetails and max borrow value
		User addedUser = register.createUser(answers, maxBorrow);
		userIO.showMessage(addedUser.getFirstName() + " " + addedUser.getUserID() + " added as "
				+ addedUser.getUserType() + " userID:" + addedUser.getUserID());
		saveUsers();
		menu.returnToMainMenu();
	}

	private User findUser() {
		// ask for usersID
		String userIDInput = userIO.getInput("Enter the members user ID");
		// find user
		User foundUser = register.findUser(userIDInput);
		// if not found end
		if (foundUser == null) {
			// user not found message and return
			userIO.showMessage("user with ID: " + userIDInput + " not found");
		}
		return foundUser;
	}

	private boolean canBorrow(User user) {
		if (!user.canBorrow()) {
			// message and return
			userIO.showMessage(user.getUserID() + " is a casual member and cant borrow items");

			return false;
		} else {
			// get open loans
			ArrayList<LoanRecord> openLoans = loanLog.getAllOpenLoans(user);
			// get max borrow
			int maxBorrow = user.getMaxBorrow();
			if (maxBorrow - openLoans.size() == 0) {
				userIO.showMessage(user.getUserID() + " has reached their limit of " + maxBorrow);
				return false;
			}
		}
		return true;
	}
	
	private void getAllUsers () {
		
		ArrayList<User> allUsers = register.getAllUsers();
		String result = String.format(USER_LAYOUT + "\n", "ID", "FirstName", "SurName", "Type");
		for(User user: allUsers) {
			result += String.format(USER_LAYOUT + "\n",user.getUserID(), user.getFirstName(), user.getsurname(), user.getUserType());
		}
		
		userIO.showMessage(result);
	}

	
//===== Admin: stock =====

	private void addStock(String formType) {
		// get required details for form passing in form type
		LinkedHashMap<String, String> answers = form.selectForm(formType);
		Media currentItem = catalogue.createMedia(formType, answers);
		userIO.showMessage(currentItem.getMediaType() + " " + currentItem.getStockID() + " " + currentItem.getTitle() + " " + "added to stock");
		menu.returnToMainMenu();
	}

	private void recordLoan() {

		// find member
		User foundUser = findUser();
		if (foundUser == null) {
			return;
		}
		if (!canBorrow(foundUser)) {
			return;
		}
		Media selectedMedia = findItem();
		if (selectedMedia == null) {
			return;
		}
		// is there already an open loan on item
		LoanRecord loan = loanLog.getOpenLoanForItem(selectedMedia);
		// yes end
		if (loan != null) {
			userIO.showMessage(selectedMedia.getStockID() + " is already on loan");
			return;
		}

		// is it already reserved and not by
		ReservationRecord reservation = reservationLog.getOpenReservations(selectedMedia);

		if (reservation != null && reservation.getUser() != foundUser) {

			userIO.showMessage(selectedMedia.getStockID() + " is reserved by another member");
			return;
		}

		// record loan
		LoanRecord loanRecord = loanLog.addLoan(foundUser, selectedMedia);
		// display success message
		userIO.showMessage("Loan " + loanRecord.getLoanID() + ": " + selectedMedia.getTitle() + " loaned to "
				+ foundUser.getUserID() + " due back " + loanRecord.getDueDate().format(DATE_FORMAT));
		// if item is reserved by foundUser close reservation
		if (reservation != null) {

			reservation.setFulfilled();
			userIO.showMessage("reservation " + reservation.getReservationID() + " closed "
					+ reservation.getFulfilled().format(DATE_FORMAT));
		}

	}

	private void returnItem() {
		User foundUser = findUser();
		if (foundUser == null) {
			return;
		}
		Media selectedMedia = findItem();
		if (selectedMedia == null) {
			return;
		}
		// is there an open loan on item
		LoanRecord loan = loanLog.getOpenLoanForItem(selectedMedia);
		if (loan == null) {
			userIO.showMessage("no open loans for " + selectedMedia.getStockID());
			return;
		}
		// get all users open loans
		ArrayList<LoanRecord> usersOpenLoans = loanLog.getAllOpenLoans(foundUser);
		for (LoanRecord record : usersOpenLoans) {
			if (record.getLoanID() == loan.getLoanID()) {
				loan.setReturnDate();
				userIO.showMessage(selectedMedia.getStockID() + " " + selectedMedia.getTitle() + " returned by "
						+ foundUser.getUserID() + " on " + loan.getReturnDate().format(DATE_FORMAT));
			} else {

				userIO.showMessage(selectedMedia.getStockID() + " is not on loan to " + foundUser.getUserID());
			}
		}

	}
	

		private void editExistingStock() {
			// fin item to be edited
			Media selectedMedia = findItem();
			if (selectedMedia == null) {
				userIO.showMessage("invalid item");
				return;
			}
			userIO.showMessage(selectedMedia.getDetails());
			// get attributes in form from form store in array
			List<String> fields = form.getFormFields(selectedMedia.getMediaType());
			// covert to hashMap so it has keys
			LinkedHashMap<String, String> optionsList = menu.numberOptions(fields);
			//add cancel
			optionsList.put("0", "cancel");
			//show menu
			userIO.showMenu(optionsList);
			String choice = userIO.getInput("Enter the number of the detail you wish to change");
		
			while (!optionsList.containsKey(choice)) {
				choice = userIO.getInput("Invalid choice please try again : ");
			}
			String keyValue = optionsList.get(choice);
			String key = form.formatKey(keyValue);
			String newValue  = userIO.getInput("Enter the new " + keyValue + ": ");
			while(newValue.isBlank()) {
				 newValue = userIO.getInput("Value can't be blank, please enter the new " + keyValue + ": ");
			}
			if(choice.equals("0")) {
				return;
			}
			if(keyValue.contains("date")) {
				   while (!Form.isValidDate(newValue)) {
				        newValue = userIO.getInput("Invalid date, please use dd/mm/yyyy: ");
				    }
			}
			userIO.showMessage(selectedMedia.getStockID() + " " + keyValue + " updated to " + newValue);
			selectedMedia.updateField(key, newValue);
		}
		
	
		private void listAllMedia() {
			
			userIO.showMenu(formatSearchResult(catalogue.getAllMedia()));
		}

	private Media findItem() {
		// ask for item wish to borrow
		String stockID = userIO.getInput("Enter stockID of the item");
		// find item by stock id
		Media selectedMedia = catalogue.findMedia(stockID);
		// doesn't exist
		if (selectedMedia == null) {
			// display item not found
			userIO.showMessage("No item found with stock ID:" + stockID);
			return selectedMedia;
		}
		return selectedMedia;
	}

//===== Helpers =====
	// loadUser from file
	private void saveUsers() {
		dataStore.saveUsers(register.getUsers());

	}

}