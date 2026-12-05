package glencaldyPackage;

import java.util.LinkedHashMap;

public class Menu {
	
	// added
	private LinkedHashMap<String, String> userMenu;
	public Menu() {
		userMenu = new LinkedHashMap<String, String>();
		
	}
	
	public void buildUserMenu(boolean canReserve) {
		// create new menu when user changes
		userMenu.clear();

		// if user can reserve have reserve in menu
		if (canReserve) {
			userMenu.put("1", "Search and Reserve Items");
		} else {
			userMenu.put("1", "Search Items");
		}
		userMenu.put("2", "Change Password");

		userMenu.put("9", "logout");
		userMenu.put("x", "Exit"); // for testing only
	}
	
	
	public LinkedHashMap<String, String> getUserMenu() {
		
		//send back a copy opposed to the original as this would allow changes 
		return new LinkedHashMap<String, String>(userMenu);
	}
	
	public boolean menuHasKey(String key) {
		return userMenu.containsKey(key);
	}
}
