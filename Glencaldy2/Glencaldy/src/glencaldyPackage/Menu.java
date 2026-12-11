package glencaldyPackage;


import java.util.LinkedHashMap;

public class Menu {

	// added
	private LinkedHashMap<String, String> userOptionsMenu;
	private LinkedHashMap<String, String> currentMenu;
	private LinkedHashMap<String, String> menuTitle;
	private String[] manageUserOptions = { "Add new user", "Record loan", "Record return", "List all users", "back" };
	private String[] manageStockOptions = { "Add new stock itme", "Edit stock item", "List all stock", "back" };
	private String[] userType = { "casual", "full", "staff", "admin" };
	private String currentMenuType;

	public Menu() {
		userOptionsMenu = new LinkedHashMap<String, String>();
		
		//build hashMap to hold menu titles 
		menuTitle = new LinkedHashMap<String, String>();
		
		menuTitle.put("userOptionsMenu", "Main menu");
		menuTitle.put("manageUsers", "User Management");
		menuTitle.put("userType", "User Type");
		

	}

	public void buildOptionsMenu(boolean canReserve, boolean isAdmin, String userType) {
		// create new menu when user changes
		userOptionsMenu.clear();
		
		// if the user can reserve have reserve in the menu

		if (canReserve) {
			userOptionsMenu.put("1", "Search and Reserve Items");
		} else {
			userOptionsMenu.put("1", "Search Items");
		}

		userOptionsMenu.put("2", "Change Password");
		
		userOptionsMenu.put("3", "View Login History");

		// if the user is admin have manage stock and manage user the menu
		if (isAdmin) {
			userOptionsMenu.put("7", "Manage Users");
			userOptionsMenu.put("8", "Manage Stock"); // for testing only
		}
		userOptionsMenu.put("9", "logout");
		if(userType.equals("admin") || userType.equals("staff") ) {
		userOptionsMenu.put("x", "Exit"); // for testing only
		}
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

	//get menu tile
	public String getCurrentMenuType() {

		return currentMenuType;
	}
	
	public String getMenuTitle(String currentMenu) {
		return menuTitle.get(currentMenu);
	}
	
	public String getKeyValue(String key) {
		return currentMenu.get(key);
	}

	public void buildNumberedMenu(String type) {
		// use type string to select desired options
		String[] selectedOptions;
		currentMenu = new LinkedHashMap<String, String>();
		// if type equals user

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