package glencaldyPackage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;

//a type of Media for journal holds the attributes only a journal has and passes the shared ones up to Media
public class Journal extends Media {

	private static final long serialVersionUID = 1L;

	// The attributes that only journal can create, update and store
	private String issn;
	private int issueNumber;
	private LocalDate dateOfIssue;
	private String subjectArea;
	private int numberOfPages;

	// creates a journal from form answers, media fills it fields first then journal
	// add its own
	public Journal(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID, answers);
		this.issn = answers.get("issn");
		// all form answers are receive as string so we have to parse to int to hold
		// number value
		this.issueNumber = Integer.parseInt(answers.get("issueNumber"));
		// all form answers are receive as string so we have to parse to LocalDate to
		// hold date value
		this.dateOfIssue = LocalDate.parse(answers.get("dateOfIssue"), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		this.subjectArea = answers.get("subjectArea");
		this.numberOfPages = Integer.parseInt(answers.get("numberOfPages"));
	}

	// identifies the item as a journal, as multiple format could share a title
	// tells Form which fields to show when editing
	public String getMediaType() {
		return "journal";
	}

	// selects the attribute that needs to be updated and updates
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
		// Attributes that belong to media are passed up to be changed
		default:
			super.updateField(key, value);

		}
	}

	// return string with its type, then Media's shared details, then the journal's
	// own fields
	@Override
	public String getDetails() {

		return "[ " + getMediaType() + " " + super.getDetails() + issn + " | " + issueNumber + " | "
				+ dateOfIssue.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " | " + subjectArea + " | "
				+ numberOfPages;
	}
}
