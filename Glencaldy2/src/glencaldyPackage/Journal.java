package glencaldyPackage;

import java.time.LocalDate;
import java.util.LinkedHashMap;

public class Journal extends Media {

	private String issn;
	private int issueNumber;
	private LocalDate dateOfIssue;
	private String subjectArea;
	private int numberOfPagers;
	
	
	public Journal(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID,answers);
		// TODO Auto-generated constructor stub
	}
	
	public String getMediaType() {
		return "journal";
	}

}
