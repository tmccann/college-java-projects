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

	// reusable format constants (date, time and tanle layouts)
	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
	private static final String USER_LAYOUT = "%-6s %-12s %-12s %-8s";
	private static final String LOAN_LAYOUT = "%-10s %-35s %-12s %-12s %-12s";
	private static final String SEARCH_LAYOUT = "%-12s %-40s %-40s %-10s %-20s %s";
	private static final String HISTORY_LAYOUT = "%-15s %-15s %-8s\n";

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
	private LibraryData data;

	public Controller() {

		// create objects the controller works with
//		register = new UserRegister();
		menu = new Menu();
		userIO = new UserIO();
		form = new Form(userIO);
		dataStore = new DataStore();
//		sessionLog = new SessionLog();
//		catalogue = new Catalogue();
//		reservationLog = new ReservationLog();
//		loanLog = new LoanLog();

		// initial values
		running = true;
		loggedIn = false;

		// load saved data, or build the default data on first run
		data = dataStore.loadData();

		// no saved file: first run, so build the default data and save it straight away
		if (data == null) {
			userIO.showMessage("No data saved , loading default data");
			data = new LibraryData();
			TestData.loadUsers(data.getRegister());
			TestData.loadMedia(data.getCatalogue());
			TestData.loadLoans(data.getLoanLog(), data.getRegister(), data.getCatalogue());
			TestData.loadSessions(data.getSessionLog(), data.getRegister());
			TestData.loadReservations(data.getReservationLog(), data.getRegister(), data.getCatalogue());
			dataStore.saveData(data);
		}

		// Controller work on the objects that get saved
		register = data.getRegister();
		catalogue = data.getCatalogue();
		loanLog = data.getLoanLog();
		reservationLog = data.getReservationLog();
		sessionLog = data.getSessionLog();

		// for Testing only
		System.out.println(
				"-------------------------------List of persistent users for prototype use only---------------------------------------------------\n");
		getAllUsers();
	
		
		System.out.println("-------------------------------List of persistent stock for prototype use only-----------------------------------------------------------------------\n");
		listAllMedia();
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------\n");
		
	}

//===== Main loop =====
	// The main loop that keeps program running: login, then the user menu, until
	// exit
	public void start() {
		while (running) {
			// Returns the program to login screen when user logs out
			while (!loggedIn && running) {
				login();

			}

			handleCurrentMenu();
		}
	}

	// Shows the current menu, gets valid choice and hand it to appropriate menu
	// handler
	private void handleCurrentMenu() {
		String currentMenu = menu.getCurrentMenuType();

		String title = menu.getMenuTitle(currentMenu);

		userIO.showMessage("*********" + title + "*********");

		userIO.showMenu(menu.getOptions());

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
			// Safety net: only run if menu is misspelled in code
			userIO.showMessage("something went wrong when trying to reach " + currentMenu);
			menu.returnToMainMenu();

		}

	}

	// Asks user for choice and compares it to the current menus keys
	// Keeps asking until a valid choice is entered
	private String getMenuChoice() {

		String choice = userIO.getInput("Please select an option: ");
		while (!menu.menuHasKey(choice)) {
			choice = userIO.getInput("Invalid choice please try again : ");

		}
		return choice;
	}

//===== Login  and logout =====

	// used to log a user in: checks their details , build their menu logs their
	// session start and welcomes them
	private void login() {
		// validate user give back the same message whether its a userID or password
		// fail
		// for security reasons
		currentUser = validateUser();
		if (currentUser == null) {
			userIO.showMessage("Invalid userID or password. Both are case sensitive");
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

			userIO.showMessage("Welcome to Glencaldy library " + currentUser.getFirstName() + " ( "
					+ currentUser.getUserType() + " )");
			saveData();
		}

	}

	// logs out user and updates SesionRecord with logout time
	// returns to login screen
	private void logout() {

		currentUser = null;

		loggedIn = false;
		currentSession.setLogOutTime();
		saveData();
	}

	// Asks user for ID and password. if both match return the user otherwise return
	// null
	private User validateUser() {

		String userInputID = userIO.getInput("Please enter your userID: ");
		String userInputPassword = userIO.getInput("Please input your password: ");

		// search register using inputUserID returns null or User.
		User foundUser = register.findUser(userInputID);

		// null check first, if no user found, no validation is done
		if (foundUser != null && foundUser.validatePassword(userInputPassword)) {
			return foundUser;
		}
		return null;

	}

//===== Menu handlers =====

	// runs the action for the chosen option
	private void handleMainMenuChoice(String choice) {

		switch (choice) {
		// 1 has varied display
		// shows Search Items unless user can reserve Search and reserve Items
		case "1":
			searchAndResrve();
			break;

		case "2":
			changePassword();
			break;

		case "3":
			viewLoginHistory();
			break;
		// only for members who can borrow
		case "4":
			viewLoanHistory();
			break;
		// only for admin
		case "7":
			menu.buildNumberedMenu("manageUsers");
			break;
		// only for admin
		case "8":
			menu.buildNumberedMenu("manageStock");
			break;

		case "9":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();

			break;
		// only for admin and staff
		case "x":
			userIO.showMessage("Thank you for using Glencaldy Library");
			logout();
			running = false;
			break;

		// safety net only getChoice has already rejected anything that doesn't match
		// available options
		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	// runs the action for the chosen Users and loan option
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
		// safety net only getChoice has already rejected anything that doesn't match
		// available options
		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	// runs the action for the stock option
	private void handleStockManagerChoice(String choice) {

		switch (choice) {

		case "1":

			menu.buildNumberedMenu("stockType");
			break;
		case "2":
			editExistingStock();
			break;

		case "3":
			listAllMedia();
			break;

		case "4":
			menu.returnToMainMenu();
			break;
		// safety net only getChoice has already rejected anything that doesn't match
		// available options
		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	// pass the selected user type to addUser with borrow limits set out in brief
	private void handleUserTypeChoice(String choice) {

		switch (choice) {
		case "1":
			addUser("member", 0);

			break;

		case "2":
			addUser("member", 4);
			break;

		// form ask if staff is admin
		case "3":
			addUser("staff", 6);
			break;

		// safety net only getChoice has already rejected anything that doesn't match
		// available options
		default:
			userIO.showMessage("Invalid Choice");
		}
	}

	// pass the selected media type to addStock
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

		// safety net only getChoice has already rejected anything that doesn't match
		// available options
		default:
			userIO.showMessage("Invalid Choice");
		}
	}

//===== User functions =====

	// checks current password, then asks for new one twice, password is saved when
	// both match
	// a maximum of 3 attempts is given to avoid the user getting stuck in this task
	private void changePassword() {

		String typedPassword = userIO.getInput("Please input current password");
		// if current password doesn't match exit
		if (!currentUser.validatePassword(typedPassword)) {
			userIO.showMessage("Password not changed");
			return;
		}
		// Initialise count for 3 tries start at 1 because of first attempt
		int count = 1;
		String typedPassword1 = userIO.getInput("Please input new password");

		String typedPasswod2 = userIO.getInput("Please re-enter new password");

		// give the user 3 attempts to get both matching and avoid getting stuck
		while (count < 3 && !typedPassword1.equals(typedPasswod2)) {

			count++;

			userIO.showMessage("Password do not match, please try again");

			typedPassword1 = userIO.getInput("Please input new password");
			typedPasswod2 = userIO.getInput("Please re-enter new password");
		}
		if (typedPassword1.equals(typedPasswod2)) {

			currentUser.changePassword(typedPassword1);

			userIO.showMessage("Your password has been changed");
			// saved straight away so new password not lost if program improperly shut down
			saveData();
		} else {
			userIO.showMessage("Too many atempts password hasnt been changed");
		}

	}

	// show current users session history
	private void viewLoginHistory() {
		TreeMap<String, SessionRecord> usersSession = sessionLog.getAllUserSessions(currentUser);

		// header show whos history is being displayed
		userIO.showMessage("Login history for " + currentUser.getUserID() + " " + currentUser.getFirstName());

		// table header added for readability
		String recordsString = String.format(HISTORY_LAYOUT, "Date", "login Time", "Logout Time");
		for (SessionRecord record : usersSession.values()) {

			String loginDate = record.getLogInDate().format(DATE_FORMAT);
			String loginTime = record.getLogInTime().format(TIME_FORMAT);
			LocalTime logOutTime = record.getLogOutTime();

			// check if logoutTime is null this prevent exception on date format on user
			// current session
			if (logOutTime == null) {
				recordsString += String.format(HISTORY_LAYOUT, loginDate, loginTime, "active");

			} else {

				recordsString += String.format(HISTORY_LAYOUT, loginDate, loginTime, logOutTime.format(TIME_FORMAT));
			}

		}
		userIO.showMessage(recordsString);
	}

	// Searches titles for a key word, numbers each result with there status
	// and lets members reserve using the number
	private void searchAndResrve() {
		// Ask for search term
		String searchTerm = userIO.getInput("Please enter a search term (or * to go back): ");
		// if "*" is enter exit
		if (searchTerm.equals("*")) {
			return;
		}
		ArrayList<Media> result = searchcatalogue(searchTerm);

		// linked hash map use as it allows for numbered keys and preserves the order of
		// the array list
		LinkedHashMap<String, String> formattedResult = formatSearchResult(result, currentUser.canReserve());

		// exits if not results returned
		if (result.size() == 0) {
			userIO.showMessage("No result found");
			return;
		}

		// header for readability
		// 5 spaces added to compensate for the numbers " 1:" that are included as part
		// of string
		showSearchHeader();
		userIO.showMenu(formattedResult);

		// casual member can't reserve so will only see the results
		if (currentUser.canReserve()) {

			// ask use to select the number of the media they wish to reserve
			String userSelected = userIO.getInput("Enter the number of the item you wish to reserve");

			// input validated against linked hash map keys
			while (!formattedResult.containsKey(userSelected)) {

				userSelected = userIO.getInput("invalid selection please try again");
			}
			if(userSelected.equals("0")) {
				return;
			}else {
				// parse to int and -1 so user selected number equals the index number
				int selectedIndex = Integer.parseInt(userSelected) - 1;

				Media selected = result.get(selectedIndex);
				reserveMedia(selected);

				
			}
			
		} else {
			return;
		}

	}

	// reserves the media if its available
	// confirms with the title stockid and reservation number
	private void reserveMedia(Media selectedMedia) {
		String stockID = selectedMedia.getStockID();
		String title = selectedMedia.getTitle();

		// checked reserved status again thats is just confirmation nothing changed
		if (reservationLog.isReserved(selectedMedia)) {
			userIO.showMessage("sorry " + stockID + " " + title + " is already reserved");

		} else {

			String message = "Reservation successful: " + title + " (" + stockID + "). Your reservation number is ";
			ReservationRecord record = reservationLog.addReservation(currentUser, selectedMedia);

			message += record.getReservationID();
			userIO.showMessage(message);

		}
		saveData();
	}

	// displays all loan history for current user
	private void viewLoanHistory() {
		ArrayList<LoanRecord> allLoans = loanLog.getAllLoans(currentUser);

		// header makes information easier to follow
		String result = String.format(LOAN_LAYOUT + "\n", "Loan ID", "Title", "Loaned", "Due", "Returned");
		for (LoanRecord loan : allLoans) {

			String returned = loan.getReturnDate() == null ? "on loan" : loan.getReturnDate().format(DATE_FORMAT);

			result += String.format(LOAN_LAYOUT + "\n", loan.getLoanID(), loan.getMedia().getTitle(),
					loan.getStartDate().format(DATE_FORMAT), loan.getDueDate().format(DATE_FORMAT), returned);
		}

		userIO.showMessage(result);
	}

	// Asks for search term and returns matching results
	private ArrayList<Media> searchcatalogue(String searchTerm) {

		// store the results in an array(search in lowercase)
		ArrayList<Media> searchResult = catalogue.searchMedia(searchTerm.toLowerCase());
		return searchResult;
	}

	// builds the number lists for use with show menu
	private LinkedHashMap<String, String> formatSearchResult(ArrayList<Media> result,boolean forSelection) {

		// linked hash map use as it allows for numbered keys and preserves the order of
		// the array list
		LinkedHashMap<String, String> menuFormat = new LinkedHashMap<String, String>();
		
		// use numbering for key
		int count = 1;
		for (Media media : result) {
			// add reservation status to result
			String reserved = reservationLog.isReserved(media) ? "reserved" : "available";
			String onLoan = loanLog.isLoaned(media) ? "out on loan" : "available";

			String resultString = String.format(SEARCH_LAYOUT, media.getStockID(), media.getTitle(),
					media.getPublisher(), media.getMediaType(), reserved, onLoan);

			menuFormat.put(String.valueOf(count), resultString);
			count++;
		}
		if(forSelection) {menuFormat.put("0", "Return to main menu");}
		return menuFormat;
	}

//===== Admin: users =====

	// Asks the form for new users details , creates the user saving there details
	// and displays their new ID
	private void addUser(String formType, int maxBorrow) {

		LinkedHashMap<String, String> answers = form.selectForm(formType);

		User addedUser = register.createUser(answers, maxBorrow);

		userIO.showMessage(addedUser.getFirstName() + " " + addedUser.getUserID() + " added as "
				+ addedUser.getUserType() + " userID:" + addedUser.getUserID());

		// saved straight away so the new user isn't lost if the program is shut down
		saveData();
		menu.buildNumberedMenu("manageUsers");
	}

	// finds user by ID returns null if user Id not found
	private User findUser() {

		String userIDInput = userIO.getInput("Enter the members user ID");

		User foundUser = register.findUser(userIDInput);

		if (foundUser == null) {

			userIO.showMessage("user with ID: " + userIDInput + " not found");
		}
		return foundUser;
	}

	// checks if a user can borrow and if they have still have loans left
	private boolean canBorrow(User user) {
		if (!user.canBorrow()) {

			userIO.showMessage(user.getUserID() + " is a casual member and can't borrow items");

			return false;
		} else {

			ArrayList<LoanRecord> openLoans = loanLog.getAllOpenLoans(user);

			int maxBorrow = user.getMaxBorrow();

			// loans available is calculate as it is never stored
			if (maxBorrow - openLoans.size() == 0) {
				userIO.showMessage(user.getUserID() + " has reached their limit of " + maxBorrow);
				return false;
			}
		}
		return true;
	}

	// shows a table of all registered users (id name and type)
	private void getAllUsers() {

		ArrayList<User> allUsers = register.getAllUsers();

		// header added for readability
		String result = String.format(USER_LAYOUT + "\n", "ID", "FirstName", "Surname", "Type");
		for (User user : allUsers) {
			result += String.format(USER_LAYOUT + "\n", user.getUserID(), user.getFirstName(), user.getSurname(),
					user.getUserType());
		}

		userIO.showMessage(result);
	}

//===== Admin: stock =====

	// Asks the form for new stock details , creates new stock item and displays its
	// new ID
	private void addStock(String formType) {

		LinkedHashMap<String, String> answers = form.selectForm(formType);

		Media currentItem = catalogue.createMedia(formType, answers);

		// safety net unlikely to be trigger but it covers create medias default of null
		if (currentItem == null) {
			userIO.showMessage("Item could not be added");
			return;
		}

		userIO.showMessage(currentItem.getMediaType() + " " + currentItem.getStockID() + " " + currentItem.getTitle()
				+ " " + "added to stock");
		
		saveData();
		menu.buildNumberedMenu("manageStock");
	
		
	}

	// records a loan after checking users user exist and can borrow, item exists,
	// item isn't already on loan or reserved by another user. closes there borrower
	// reservation if it exists
	private void recordLoan() {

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

		// reserved by another user loan refused
		ReservationRecord reservation = reservationLog.getOpenReservations(selectedMedia);

		if (reservation != null && reservation.getUser() != foundUser) {

			userIO.showMessage(selectedMedia.getStockID() + " is reserved by another member");
			return;
		}

		LoanRecord loanRecord = loanLog.addLoan(foundUser, selectedMedia);

		userIO.showMessage("Loan " + loanRecord.getLoanID() + ": " + selectedMedia.getTitle() + " loaned to "
				+ foundUser.getUserID() + " due back " + loanRecord.getDueDate().format(DATE_FORMAT));

		// reserved by this borrower fulfil reservation
		if (reservation != null) {

			reservation.setFulfilled();
			userIO.showMessage("reservation " + reservation.getReservationID() + " closed "
					+ reservation.getFulfilled().format(DATE_FORMAT));
		}
		saveData();
	}

	// checks the item is on loan to this member, then sets return date closing the
	// loan
	private void returnItem() {
		User foundUser = findUser();
		if (foundUser == null) {
			return;
		}
		
		ArrayList<LoanRecord> usersOpenLoans = loanLog.getAllOpenLoans(foundUser);
		
		if(usersOpenLoans.isEmpty()) {
			
			userIO.showMessage(foundUser.getUserID() + " " + foundUser.getFirstName() + " " + "has no open loans");
			return;
		}
		
		List<String> openLoans = new ArrayList<>();
		for (LoanRecord record : usersOpenLoans) {
		    openLoans.add(record.getMedia().getStockID() + " " + record.getMedia().getTitle());
		}
		
		LinkedHashMap<String, String> loanMenu = menu.numberOptions(openLoans);
		loanMenu.put("0","back");
		userIO.showMenu(loanMenu);
		
		String choice = userIO.getInput("please select the number of the item being returned");
		
		while (!loanMenu.containsKey(choice)) {
		    choice = userIO.getInput("Invalid selection, please enter the number of the item to be returned");
		}

		if (choice.equals("0")) {
		    return;
		}
		LoanRecord loan = usersOpenLoans.get(Integer.parseInt(choice)-1);
		Media returnedItem = loan.getMedia();
		loan.setReturnDate();
		
		userIO.showMessage(returnedItem.getStockID() + " " + returnedItem.getTitle() + " returned by "
		        + foundUser.getUserID() + " on " + loan.getReturnDate().format(DATE_FORMAT));
		saveData();
		
	}

	// find an item, lets admin pick what field to update and enter a new value
	// then update item
	private void editExistingStock() {
		// fin item to be edited
		Media selectedMedia = findItem();
		if (selectedMedia == null) {
			userIO.showMessage("invalid item");
			return;
		}
		userIO.showMessage(selectedMedia.toString());

		// feild names come from form so adding and editing use the list and keys
		List<String> fields = form.getFormFields(selectedMedia.getMediaType());

		// covert to hashMap so it has keys
		LinkedHashMap<String, String> optionsList = menu.numberOptions(fields);

		// add cancel
		optionsList.put("0", "cancel");

		userIO.showMenu(optionsList);
		String choice = userIO.getInput("Enter the number of the detail you wish to change");

		while (!optionsList.containsKey(choice)) {
			choice = userIO.getInput("Invalid choice please try again : ");
		}
		String keyValue = optionsList.get(choice);

		// turns any key with spaces into camelCase the same key the constructors use
		String key = form.formatKey(keyValue);

		String newValue = userIO.getInput("Enter the new " + keyValue + ": ");

		while (newValue.isBlank()) {
			newValue = userIO.getInput("Value can't be blank, please enter the new " + keyValue + ": ");
		}
		if (choice.equals("0")) {
			return;
		}
		if (keyValue.contains("date")) {
			while (!Form.isValidDate(newValue)) {
				newValue = userIO.getInput("Invalid date, please use dd/mm/yyyy: ");
			}
		}
		// updated in place so loans and reservation still work
		selectedMedia.updateField(key, newValue);

		userIO.showMessage(selectedMedia.getStockID() + " " + keyValue + " updated to " + newValue);
		saveData();
	}

	// list all stock with its status
	private void listAllMedia() {
		showSearchHeader();
		userIO.showMenu(formatSearchResult(catalogue.getAllMedia(),false));
	}

	// finds stock item by stock ID return media record if found, null if not
	private Media findItem() {

		String stockID = userIO.getInput("Enter stockID of the item");

		Media selectedMedia = catalogue.findMedia(stockID);

		if (selectedMedia == null) {

			userIO.showMessage("No item found with stock ID:" + stockID);
		}
		return selectedMedia;
	}

//===== Helpers =====
	// saves all everything to file; called after every change so nothing is lost
	private void saveData() {
		dataStore.saveData(data);

	}

	// display header for search results
	private void showSearchHeader() {
		// 5 spaces added to compensate for the numbers " 1:" that are included as part
		// of string
		userIO.showLine(String.format("     " + SEARCH_LAYOUT, "Stock ID", "Title", "Publisher", "Type",
				"Reservation Status", "Loan Status"));

	}

}