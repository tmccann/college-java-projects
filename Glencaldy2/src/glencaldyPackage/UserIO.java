package glencaldyPackage;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.Set;

public class UserIO {

	private Scanner userInput;

	public UserIO() {

		// create scanner object
		userInput = new Scanner(System.in);

	}

	// display a question and get users input a blank line added for consistent
	// format
	public String getInput(String inputMessage) {
		// output message
		System.out.println(inputMessage);
		// get user input
		String input = userInput.nextLine();
		// add a line for formatting
		System.out.println("");
		return input;
	}
	
	// prints a line with no blank line after, for table headers
	public void showLine(String text) {
	    System.out.println(text);
	}

	// display a message to user, a blank line added for consistent format
	public void showMessage(String outputMessage) {
		// display message to user
		System.out.println(outputMessage);
		// extra line
		System.out.println("");
	}

	// display each option using maps key and value
	public void showMenu(HashMap<String, String> menu) {

		// get all options keys from the map
		Set<String> keys = menu.keySet();
		// for each key get its value
		for (String key : keys) {
			// display key value pair)
			System.out.println(String.format("%3s: %s", key, menu.get(key)));

		}
		// extra lines for consistent formatting
		System.out.println("");
		System.out.println("");
	}
}