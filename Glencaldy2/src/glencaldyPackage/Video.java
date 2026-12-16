package glencaldyPackage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;

public class Video extends Media {
	
	private static final long serialVersionUID = 1L;
	
	private int runningTime;
	private String videoFormat;
	private String genre;
	private String storageCaseType;

	public Video(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID,answers);
		
		this.runningTime = Integer.parseInt(answers.get("runningTime"));
		this.videoFormat = answers.get("videoFormat");
		this.genre = answers.get("genre");
		this.storageCaseType = answers.get("storageCaseType");
	}
	

	public String getMediaType() {
		return "video";
	}
	
	@Override
	public String getDetails() {
		
		return  "[ " +  getMediaType() + " " +  super.getDetails() + runningTime 
				+ " | " + videoFormat + " | " + genre + " | " + storageCaseType;
	  

	}
	
	@Override
	public void updateField(String key, String value) {
		switch (key) {
		case "runningTime":
			this.runningTime = Integer.parseInt(value);
			break;
		case "issueNumber":
			this.videoFormat = value;
			break;
		case "dateOfIssue":
			this.genre = value;
			break;
		case "storageCaseType":
			this.storageCaseType = value;
		default:
			super.updateField(key, value);

		}
	}

}
