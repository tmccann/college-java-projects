package glencaldyPackage;

import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;

//creates a book from form answers, media fills it fields first then book add its own
public class Book extends Media {
	
	
	private static final long serialVersionUID = 1L;
	
	//The attributes  that only Book can create, update and store
	private String isbn;
	private String author;
	private String subjectArea;
	private int numberOfPages;

	// creates a book from form answers, media fills it fields first then book add its own
	public Book(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID, answers);
		this.isbn = answers.get("isbn");
		this.author = answers.get("author");
		this.subjectArea = answers.get("subjectArea");
		//all form answers are receive as string so we have to parse to int to hold number value
		this.numberOfPages = Integer.parseInt(answers.get("numberOfPages"));
	}

	// identifies the item as a book, as multiple format could share a title 
	//tells Form which fields to show when editing
	public String getMediaType() {
		return "book";
	}
	
	//selects the attribute that needs to be updated and updates
	@Override
	public void updateField(String key, String value) {
		switch (key) {
		case "isbn":
			this.isbn = value;
			break;
		case "author":
			this.author = value;
			break;
		case "subjectArea":
			this.subjectArea = value;
			break;
		case "numberOfPages":
			this.numberOfPages = Integer.parseInt(value);
			break;
		//Attributes that belong to media are passed up to be changed
		default:
			super.updateField(key, value);

		}
	}

	
	//return string with its type, then Media's shared details, then the book's own fields
	@Override
	public String getDetails() {

		return "[ " + getMediaType() + " " + super.getDetails() + isbn + " | " + author + " | "
				+ subjectArea + " | " + numberOfPages;
	}
	

}
