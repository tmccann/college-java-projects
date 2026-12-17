package glencaldyPackage;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

//only class that interacts with the user for both input and output 
//testing or debug message use System.out.println(); making them easier to find

public class UserIO {

	private Scanner userInput;

	public UserIO() {


		userInput = new Scanner(System.in);

	}

	// display a question and get users input a blank line added for consistent format
	public String getInput(String inputMessage) {
	
		System.out.println(inputMessage);
	
		String input = userInput.nextLine();
		// 
		System.out.println("");
		return input;
	}
	
	// prints the text with no blank line after, for table headers
	public void showLine(String text) {
	    System.out.println(text);
	}

	// display a message to user, a blank line added for consistent format
	public void showMessage(String outputMessage) {

		System.out.println(outputMessage);
	
		System.out.println("");
	}

	// display each option using maps key and value
	public void showMenu(HashMap<String, String> menu) {

	
		Set<String> keys = menu.keySet();
		
		for (String key : keys) {
	
			System.out.println(String.format("%3s: %s", key, menu.get(key)));

		}
		// extra lines for consistent formatting
		System.out.println("");
		System.out.println("");
	}
}