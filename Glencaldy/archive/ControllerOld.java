package glencaldyPackage;

//import java.util.ArrayList;

//controls the flow of the application.
//The conductor of operations within the application. coordinates everything but doesn't do the work
public class ControllerOld {

//	// Objects the controller uses
//	private UserRegister register;
//	private UserIO userIO;
//	private Catalogue catalogue;
//	private ReservationLog reservationLog;
//
//	// current state of session
//	private User currentUser;
//	private String currentChoice;
//	private boolean login;
//	private boolean running;
//
//	public ControllerOld() {
//		register = new UserRegister();
//		userIO = new UserIO();
//		catalogue = new Catalogue();
//		reservationLog = new ReservationLog();
//		login = false;
//		running = true;
//	}
//
//	// start initiate code
//	public void start() {
//	
//		// test books hard coded
//		catalogue.addBook("Learning Java", "Pearson", 2500);
//		catalogue.addBook("Java for Beginners", "O'Reilly", 1999);
//		catalogue.addBook("Gardening Basics", "Collins", 1200);
//		// test videos hard coded
//		catalogue.addVideo("Basic Electronics", "BBC", 899);
//		catalogue.addVideo("The Java Story", "Warner", 1050);
//		catalogue.addVideo("Space Explorers", "Universal", 1500);
//		
//		//test reservation data hard coded 
//		
//		while (running) {
//			while (!login && running) {
//				login();
//			}
//			menu();
//		}
//		System.out.println("Goodbye");
//
//	}
//
//	// menu
//	private void menu() {
//		
//
//	}
//
//	// Method to log in
//	private void login() {
//		// ask user to input id and password
//		String userID = userIO.getInput("userID");
//		String password = userIO.getInput("password");
//		// ask register to find user
//		currentUser = register.findUser(userID);
//		// if passwords matches users stored details
//		if (currentUser != null) {
//			login = currentUser.validatePassword(password);
//		}
//		// if userId or password do not match stored display invalid message
//		if (login) {
//			System.out.println("welcome " + currentUser.getFirstName());
//			userIO.createMenu(currentUser);
//			// else if they match
//		} else {r
//			System.out.println("invalid details");
//		}
//
//	}
//
//	// logout
//	private void logout() {
//		currentUser = null;
//		login = false;
//	}
//
//	// search catalogue
//	private void searchCatalogue() {
//		String searchTerm = userIO.getInput("serach term");
//		ArrayList<Media> result = catalogue.searchMedia(searchTerm);
//		if (result.size() > 0) {
//			boolean canReserve = currentUser.canReserve();
//			userIO.displayResult(canReserve, result);
//			if (canReserve) {
//				int count = 0;
//				int selectedNum = userIO.reserveMenu(count);
//				while(selectedNum > result.size() || selectedNum <= 0) {
//					count++;
//					selectedNum = userIO.reserveMenu(count);
//				}
//				ArrayList<Media> selected = new ArrayList<Media>();
//				selected.add(result.get(selectedNum - 1));
//				reserveMedia(selected);
//				
//			}
//		} else {
//			System.out.println("nothing found");
//		}
//		
//	}
//	
//	public void reserveMedia(ArrayList<Media> selected) {
//		
//		Media item = selected.get(0);
//		reservationLog.addReservation(currentUser, item);
//		System.out.print("found record: ");
//		//test reserve 
//		ReservationRecord test = reservationLog.findRecord("T00000001");
//		System.out.println("record " + test.getReservationID() + " exists");
//		ReservationRecord test2 = reservationLog.findRecord("T00000002");
//		System.out.println(test2);
//
//	}
	
}