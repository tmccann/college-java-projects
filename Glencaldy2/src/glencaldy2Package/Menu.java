package glencaldy2Package;

import java.util.LinkedHashMap;

public class Menu {

	// added
	private LinkedHashMap<String, String> userOptionsMenu;
	private LinkedHashMap<String, String> currentMenu;
	private String[] manageUserOptions = { "Add new user", "Record loan", "Record return", "List all users", "back" };
	private String[] manageStockOptions = { "Add new stock itme", "Edit stock item", "List all stock", "back" };
	private String[] userType = { "casual", "full", "staff", "admin" };
	private String currentMenuType;

	public Menu() {
		userOptionsMenu = new LinkedHashMap<String, String>();

	}

	public void buildOptionsMenu(boolean canReserve, boolean isAdmin) {
		// create new menu when user changes
		userOptionsMenu.clear();
		// if the user can reserve have reserve in the menu

		if (canReserve) {
			userOptionsMenu.put("1", "Search and Reserve Items");
		} else {
			userOptionsMenu.put("1", "Search Items");
		}

		userOptionsMenu.put("2", "Change Password");

		// if the user is admin have manage stock and manage user the menu
		if (isAdmin) {
			userOptionsMenu.put("7", "Manage User's");
			userOptionsMenu.put("8", "Manage Stock"); // for testing only
		}
		userOptionsMenu.put("9", "logout");
		userOptionsMenu.put("x", "Exit"); // for testing only

		// currentMenu set to userMenu so get options is reusable
		currentMenu = new LinkedHashMap<String, String>();
		currentMenu = userOptionsMenu;
		currentMenuType = "userOptionsMenu";
	}

	public LinkedHashMap<String, String> getOptions() {

		// send back a copy opposed to the original as this would allow changes
		return new LinkedHashMap<String, String>(currentMenu);
	}

	public boolean menuHasKey(String key) {

		return currentMenu.containsKey(key);
	}

	//
	public String getCurrentMenuType() {

		return currentMenuType;
	}
	
	public String getKeyValue(String key) {
		return currentMenu.get(key);
	}

	public void buildNumberedMenu(String type) {
		// use typee string to select desired options
		String[] selectedOptions;
		currentMenu = new LinkedHashMap<String, String>();
		// if type equals user
//		System.out.println("buildernumber selected ");
		switch (type) {

		case "manageUsers":
			selectedOptions = manageUserOptions;
			currentMenuType = "manageUsers";
			break;
		case "manageStock":
			selectedOptions = manageStockOptions;
			currentMenuType = "manageStock";
			break;

		case "userType":
			selectedOptions = userType;
			currentMenuType = "userType";
			break;

		default:
			 System.out.println("No switch for menu type: " + currentMenu);
			selectedOptions = manageUserOptions;
			currentMenuType = "manageUsers";
		   
			break;
		}
			
			// key for numbering the keys
			int key = 1;
			// loop over array and place in to Link hash map with numbered keys
			for (String option : selectedOptions) {
				currentMenu.put(String.valueOf(key), option);
				// increment key
				key++;
			}

	}
	
	public void returnToMainMenu() {
		currentMenu = userOptionsMenu;
		currentMenuType = "userOptionsMenu";
	}
	

}
