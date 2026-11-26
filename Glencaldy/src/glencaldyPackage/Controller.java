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

	public Controller() {
		register = new UserRegister();
		userIO = new UserIO();
		login = false;

	}

	// start initiate code
	public void start() {
		register.addUser("T001", "tommy", "test123");
		while (!login) {
			login();
		}
	}

	// Method to log in
	public void login() {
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
			menu();
			// else if they match
		} else {
			System.out.println("invalid details");
		}

	}

	// menu
	public void menu() {
		//use while loop so menu persists when logged in
		while (login) {
			currentChoice = userIO.showMenu();

			switch (currentChoice) {
			//1 search catalogue
			case "1":
				System.out.println("Search catalogue");
				break;
			//2 reserve item
			case "2":
				System.out.println("Reserve Item");
				break;
			//3 log out
			case "3":
				logout();
				break;
			//defualt anything else
			default:
				System.out.println("Invalid Choice");

			}
		}
	}

	// logout
	public void logout() {
		currentUser = null;
		login = false;
	}

}