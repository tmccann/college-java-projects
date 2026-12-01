package glencaldyPackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

public class UserIO {

	private Scanner userInput;



	public UserIO() {

		userInput = new Scanner(System.in);
	
	}

	public String getInput(String inputMessage) {
		System.out.println(inputMessage);
		String input = userInput.nextLine();
		System.out.println("");
		return input;
	}
	
	public void showMessage(String outputMessage) {
		System.out.println(outputMessage);
		System.out.println("");
	}
	

	public void showMenu(LinkedHashMap<String, String> userMenu) {
		Set<String> keys = userMenu.keySet();
		for (String key : keys) {
			System.out.println(key + ": " + userMenu.get(key));

		}
		System.out.println("");
		System.out.println("");	
		
	}
	
 
	

//	// search menu
//	public void displayResult(boolean canReserve,ArrayList<Media> searchResult) {
//		int itemCount = 0;
//		for (Media item : searchResult) {
//			itemCount++;
//			if(canReserve) {
//				System.out.printf("%s %-10s %-40s %s%n", itemCount, item.getStockID(), item.getTitle(), item.getPublisher());
//			}else {
//				System.out.printf("%s %-10s %-40s %s%n", itemCount, item.getStockID(), item.getTitle(), item.getPublisher());
//			}
//		}
//	}
//	
//	public int reserveMenu(int count) {
//		if(count > 0) {
//			System.out.println("Invalid selection please re enter");
//		}else {
//			System.out.println("select the number of the book you like to reserve ");
//		}
//		int selected = userInput.nextInt();
//		userInput.skip("\n");	
//		
//		return selected;
//		
//	}

}
