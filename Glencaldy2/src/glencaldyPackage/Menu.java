package glencaldyPackage;


import java.util.LinkedHashMap;
import java.util.List;

//builds and stores menu options, keeping track of which menu is being used and selects the right menu for the user type
public class Menu {


	private LinkedHashMap<String, String> mainMenuOptions;
	private LinkedHashMap<String, String> currentMenu;
	private LinkedHashMap<String, String> menuTitle;
	private List<String> manageUserOptions = List.of("Add new user", "Record loan", "Record return", "List all users", "back" );
	private List<String> manageStockOptions = List.of( "Add new stock item", "Edit stock item", "List all stock", "back" );
	private List<String>  userType =List.of("casual", "full", "staff" );
	private List<String> stockType= List.of("book", "journal", "video", "cd");
	private String currentMenuType;

	public Menu() {
		mainMenuOptions = new LinkedHashMap<String, String>();
		
		//build hashMap to hold menu titles 
		menuTitle = new LinkedHashMap<String, String>();
		
		menuTitle.put("mainMenuOptions", "Main menu");
		menuTitle.put("manageUsers", "User and Loan Management");
		menuTitle.put("manageStock", "Stock Management");
		menuTitle.put("userType", "User Type");
		menuTitle.put("stockType", "Stock Type");
		

	}

	public void buildOptionsMenu(boolean canReserve, boolean isAdmin, String userType) {
		// create new menu when user changes
		mainMenuOptions.clear();
		
	
		if (canReserve) {
			mainMenuOptions.put("1", "Search and Reserve Items");
		} else {
			mainMenuOptions.put("1", "Search Items");
		}

		mainMenuOptions.put("2", "Change Password");
		
		mainMenuOptions.put("3", "View Login History");
		if(canReserve) {
			
			mainMenuOptions.put("4",  "View Loan History");
		}
		
		
		//Admin start at 7 this allows for room for more user functionality  while the menu position stay consistent
		if (isAdmin) {
			
			mainMenuOptions.put("7", "Manage Users and Loans");
			mainMenuOptions.put("8", "Manage Stock"); 
		}
		
		mainMenuOptions.put("9", "logout");
		
		//only staff can shut down, to keep the system active and prevent user getting access to the underlying system
		if(userType.equals("admin") || userType.equals("staff") ) {
		mainMenuOptions.put("x", "Exit");
		}
		
		// currentMenu set to userMenu so get options is reusable
		currentMenu = new LinkedHashMap<String, String>();
		currentMenu = mainMenuOptions;
		currentMenuType = "mainMenuOptions";
	}

	
	public LinkedHashMap<String, String> getOptions() {

		// send back a copy opposed to the original as this would allow changes
		return new LinkedHashMap<String, String>(currentMenu);
	}

	
	//check the users input matches with a key in chosen menu 
	public boolean menuHasKey(String key) {

		return currentMenu.containsKey(key);
	}


	public String getCurrentMenuType() {

		return currentMenuType;
	}
	
	public String getMenuTitle(String currentMenu) {
		return menuTitle.get(currentMenu);
	}
	
	
	public String getKeyValue(String key) {
		return currentMenu.get(key);
	}
	
	// use type string to select desired options
	public void buildNumberedMenu(String type) {
		
		currentMenu = new LinkedHashMap<String, String>();
		switch (type) {

		case "manageUsers":
			currentMenu = numberOptions(manageUserOptions);
			currentMenuType = "manageUsers";
			break;
		case "manageStock":
			currentMenu = numberOptions(manageStockOptions);
			currentMenuType = "manageStock";
			break;

		case "userType":
			currentMenu = numberOptions(userType);
			currentMenuType = "userType";
			break;
		case "stockType":
			currentMenu = numberOptions(stockType);
			currentMenuType = "stockType";
			break;

		default:
			currentMenu = numberOptions(manageUserOptions);
			currentMenuType = "manageUsers";
		   
		}
	}
	
	//loops through the list of option providing a numbered  for each
	public LinkedHashMap<String, String> numberOptions(List<String> options){
	
		LinkedHashMap<String, String> numberedOptions = new LinkedHashMap<String, String>() ;
	
		int key = 1;
		
		for (String option : options) {
			numberedOptions.put(String.valueOf(key), option);

			key++;
		}
		return numberedOptions;
		
	}
			
	
	public void returnToMainMenu() {
		currentMenu = mainMenuOptions;
		currentMenuType = "mainMenuOptions";
	}
	

	
}