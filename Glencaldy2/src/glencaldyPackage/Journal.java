package glencaldyPackage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;

public class Journal extends Media {

	private static final long serialVersionUID = 1L;
	
	private String issn;
	private int issueNumber;
	private LocalDate dateOfIssue;
	private String subjectArea;
	private int numberOfPages;

	
	public Journal(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID,answers);
		this.issn = answers.get("issn");
		this.issueNumber = Integer.parseInt(answers.get("issueNumber"));
		this.dateOfIssue =  LocalDate.parse(answers.get("dateOfIssue"), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		this.subjectArea = answers.get("subjectArea");
		this.numberOfPages = Integer.parseInt(answers.get("numberOfPages"));
	}
	
	public String getMediaType() {
		return "journal";
	}
	
	
	@Override
	public void updateField(String key, String value) {
		switch (key) {
		case "issn":
			this.issn = value;
			break;
		case "issueNumber":
			this.issueNumber = Integer.parseInt(value);
			break;
		case "dateOfIssue":
			this.dateOfIssue = LocalDate.parse(value, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			break;
		case "subjectArea":
			this.subjectArea = value;
			break;
		case "numberOfPages":
			this.numberOfPages = Integer.parseInt(value);
			break;
		default:
			super.updateField(key, value);

		}
	}
	

	@Override 
	public String getDetails() {
	
		return  "[ " +  getMediaType() + " " +  super.getDetails() + issn + " | " + issueNumber
				+ " | " + dateOfIssue.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " | " + subjectArea + " | " + numberOfPages;
	}
}
