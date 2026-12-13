package glencaldyPackage;

import java.util.LinkedHashMap;

public class Video extends Media {
	
	
	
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

}
