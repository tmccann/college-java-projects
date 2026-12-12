package glencaldyPackage;

import java.time.LocalDate;

public class Journal extends Media {

	private String issn;
	private int issueNumber;
	private LocalDate DateOfIssue;
	private String subjectArea;
	private int numberOfPagers;
	
	
	public Journal(String stockID, String title, String publisher, int costPrice) {
		super(stockID, title, publisher, costPrice);
		// TODO Auto-generated constructor stub
	}

}
