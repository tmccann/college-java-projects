package glencaldyPackage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.LinkedHashMap;

public class Form {

	private LinkedHashMap<String, String> answers;
	private String[] userBase = { "first name", "surname" };
	private String[] member = { "date of birth", "address", "town", "postcode", "telephone", "password" };
	private String[] staff = { "staff ID", "staff Email", "internal extention","isAdmin", "password" };
	private UserIO userIO;

	public Form(UserIO userIO) {

		answers = new LinkedHashMap<String, String>();
		this.userIO = userIO;

	}
	
	public LinkedHashMap<String, String> selectForm(String formType) {
		System.out.println(formType);
		if(formType.equals("member") || formType.equals("staff")) {
			getUserDetails(formType);
		}
		else {
			getStockDetails();
		}
		return answers;
	}
	
	
	public void getUserDetails(String type) {
		answers.clear();
		askQuestions(userBase);
		if(type.equals("member") || type.equals("casual")) {
			
			askQuestions(member);
		}else {
			askQuestions(staff);
		}
		
	}
	
	public void getStockDetails(){
		answers.clear();
		
	}


	public void askQuestions (String[] questions) {
		String prompt = "Enter the new users ";
		String questionToKey;
		String answer;
		for(String question: questions) {
			//isDmin works as a key but need clearer question
			if(question.equals("isAdmin")) {
				answer = userIO.getInput("Is the new user an admin? (yes/no)");
				while(!answer.equals("yes") && !answer.equals("no") ) {
					answer = userIO.getInput("Invalid please enter yes or no");
				}
			}else {
			answer = userIO.getInput(prompt + question);
			}
			while(answer.length() == 0) {
				userIO.showMessage("invalid input");
				answer = userIO.getInput(prompt + question);
			}
			while(question.equals("date of birth") && !isValidDate(answer)) {
				userIO.showMessage("invalid input");
				answer = userIO.getInput(prompt + question);
			}
			if(question.contains(" ")) {
				questionToKey = formatKey(question);
			}else {
				questionToKey = question;
			}
			answers.put(questionToKey,answer);
			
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

	private boolean isValidDate(String dateStr) {
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
					.withResolverStyle(ResolverStyle.STRICT);
			LocalDate.parse(dateStr, formatter);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}

}