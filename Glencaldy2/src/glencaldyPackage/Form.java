package glencaldyPackage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

public class Form {

	private LinkedHashMap<String, String> answers;
	private String[] userBase = { "first name", "surname" };
	private String[] member = { "date of birth", "address", "town", "postcode", "telephone", "password" };
	private String[] staff = { "staff ID", "staff Email", "internal extention", "isAdmin", "password" };
	private String[] stockBase = { "title", "publisher", "cost price" };
	private String[] book = { "isbn", "author", "subject area", "number of pages" };
	private String[] journal = { "issn", "issue number", "date of issue", "subject area", "number of pages" };
	private String[] video = { "running time", "video format", "genre", "storage case type" };
	private String[] compactDisc = { "running time", "cd type", "number of tracks", "artist", "storage case type" };

	private UserIO userIO;
 
	public Form(UserIO userIO) {

		answers = new LinkedHashMap<String, String>();
		this.userIO = userIO;

	}

	public LinkedHashMap<String, String> selectForm(String formType) {
		System.out.println(formType);
		if (formType.equals("member") || formType.equals("staff")) {
			getUserDetails(formType);

		} else {
			getStockDetails(formType);
		}
		return answers;
	}

	public void getUserDetails(String formType) {
		String prompt = "Enter the user's ";
		answers.clear();
		askQuestions(userBase, prompt);
		if (formType.equals("member") || formType.equals("casual")) {

			askQuestions(member, prompt);
		} else {
			askQuestions(staff, prompt);
		}

	}

	public void getStockDetails(String formType) {
		String prompt = "Enter the " + formType + "'s ";
		answers.clear();
		askQuestions(stockBase, prompt);
		switch (formType) {

		case "book":

			askQuestions(book, prompt);
			break;

		case "journal":

			askQuestions(journal, prompt);
			break;

		case "video":

			askQuestions(video, prompt);
			break;
		case "compactDisc":

			askQuestions(compactDisc, prompt);
			break;

		}

	}
	
	public List<String> getFormFields(String type){
		List<String> fields = new ArrayList<String>(Arrays.asList(stockBase));
		
		switch(type) {
		 
		case "book":
			fields.addAll(Arrays.asList(book));
			break;
			
		case "journal":
			fields.addAll(Arrays.asList(journal));
			break;
		case "video":
			fields.addAll(Arrays.asList(video));
			break;
		case "compactDisc":
			fields.addAll(Arrays.asList(compactDisc));
			break;
		}
		
		return fields;
	}

	public void askQuestions(String[] questions, String prompt) {
		String questionToKey;
		String answer;
	
	
		for (String question : questions) {
			// isAdmin works as a key but need clearer question
			if (question.equals("isAdmin")) {
				answer = userIO.getInput("Is the new user an admin? (yes/no)");
				while (!answer.equals("yes") && !answer.equals("no")) {
					answer = userIO.getInput("Invalid please enter yes or no");
				}
			} else {
				if(question.contains("date")) {
					answer = userIO.getInput(prompt + question  +  "(dd/mm/yyyy)");
				}else {
				answer = userIO.getInput(prompt + question);
				}
			}
			while (answer.length() == 0) {
				userIO.showMessage("invalid input");
				answer = userIO.getInput(prompt + question);
			}
			while((question.contains("number") || question.contains("time")) && !isValidNumber(answer)){
				answer = userIO.getInput("Invalid input please enter a whole number (no letter or decimals)");
			}
			while(question.contains("cost") && !isValidPrice(answer)) {
				answer = userIO.getInput("Invalid input please enter price in pounds e.g. 15.99");
			}
			while (question.contains("date") && !isValidDate(answer)) {

					answer = userIO.getInput("Invalid input please enter date using dd/mm/yyyy format");
				}
			if (question.contains(" ")) {
				questionToKey = formatKey(question);
			} else {
				questionToKey = question;
			}
			answers.put(questionToKey, answer);

		}
	}

	public String formatKey(String key) {

		String[] splitWords = key.split(" ");
		String formatKey = splitWords[0];
		for (int i = 1; i < splitWords.length; i++) {
			String capitaliseWord = splitWords[i].substring(0, 1).toUpperCase() + splitWords[i].substring(1);
			formatKey += capitaliseWord;
		}
		return formatKey;
	}

	public static boolean isValidDate(String dateStr) {
		try {
			LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT));
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}
	
	public static boolean isValidNumber(String num) {
		try {
			Integer.parseInt(num);
			return true;
		}catch(NumberFormatException e){
			return false;
		}
	}
	
	public static boolean isValidPrice(String text) {
		   return text.matches("\\d+(\\.\\d{1,2})?");
	}
}