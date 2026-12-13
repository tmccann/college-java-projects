package glencaldyPackage;

import java.util.LinkedHashMap;

public class Book extends Media {
	
	private String isbn;
	private String author;
	private String subjectArea;
	private int numberOfPages;
	
	

	public Book(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID, answers);
		this.isbn = answers.get("isbn");
		this.author = answers.get("author");
		this.subjectArea = answers.get("subjectArea");
		this.numberOfPages = Integer.parseInt(answers.get("numberOfPages"));
	}

	public String getMediaType() {
		return "book";
	}

}
