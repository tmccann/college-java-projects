package glencaldyPackage;

import java.util.LinkedHashMap;

public class CompactDisc extends Media {
	
	private int runningTime;
	private String cdType;
	private int numberOfTracks;
	private String artist;
	private String storageCaseType;;

	public CompactDisc(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID,answers);
		this.runningTime = Integer.parseInt(answers.get("runningTime"));
		this.cdType= answers.get("cdType");
		this.numberOfTracks = Integer.parseInt(answers.get("numberOfTracks"));
		this.artist = answers.get("artist");
		this.storageCaseType = answers.get("storageCaseType");
	}

	public String getMediaType() {
		return "cd";
	}
}
