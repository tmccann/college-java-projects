package glencaldyPackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

public class UserIO {

	private Scanner userInput;
	private LinkedHashMap<String, String> options;


	public UserIO() {

		userInput = new Scanner(System.in);
		options = new LinkedHashMap<String, String>();
	}

	public String getInput(String type) {
		System.out.println("please input your " + type);
		String input = userInput.nextLine();
		return input;
	}

	public String showMenu() {

		Set<String> keys = options.keySet();
		for (String key : keys) {
			System.out.println(key + ": " + options.get(key));

		}
		System.out.println("");
		System.out.println("");
		System.out.println("Please enter you choice:");
		String choice = userInput.nextLine();
		if (options.containsKey(choice)) {
			return choice;
		} else
			return "";

	}

	public void createMenu(User currentUser) {
		// create new menu when user changes
		options.clear();
		options.put("1", "Search Catalogue");
		if (currentUser.canReserve()) {
			options.put("2", "Reserve Item");
		}
		options.put("3", "Change Password");
		if (currentUser.isAdmin()) {
			options.put("8", "Admin Menu");

		}
		options.put("9", "logout");
		options.put("x", "Exit");

	}

	// search menu
	public void displayResult(boolean canReserve,ArrayList<Media> searchResult) {
		int itemCount = 0;
		for (Media item : searchResult) {
			itemCount++;
			if(canReserve) {
				System.out.printf("%s %-10s %-40s %s%n", itemCount, item.getStockID(), item.getTitle(), item.getPublisher());
			}else {
				System.out.printf("%s %-10s %-40s %s%n", itemCount, item.getStockID(), item.getTitle(), item.getPublisher());
			}
		}
	}
	
	public int reserveMenu(int count) {
		if(count > 0) {
			System.out.println("Invalid selection please re enter");
		}else {
			System.out.println("select the number of the book you like to reserve ");
		}
		int selected = userInput.nextInt();
		userInput.skip("\n");	
		
		return selected;
		
	}

}
