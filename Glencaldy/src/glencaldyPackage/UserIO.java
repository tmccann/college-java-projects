package glencaldyPackage;

import java.util.HashMap;
import java.util.Scanner;

public class UserIO {

	Scanner userInput;

	public UserIO() {

		userInput = new Scanner(System.in);
	}

	public String getLoginInput(String type) {
		System.out.println("please input your " + type);
		String input = userInput.nextLine();
		return input;
	}

	public String showMenu() {

		System.out.println("Please select an option");
		System.out.println("1. Search Catalogue");
		System.out.println("2. Reserve Item");
		System.out.println("3. Log Out");
		System.out.println("4. Exit");

		String choice = userInput.nextLine();
		return choice;
	}

}
