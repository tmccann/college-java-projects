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
	
	@Override
	public void updateField(String key, String value) {
		switch (key) {
		case "runningTime":
			this.runningTime = Integer.parseInt(value);
			break;
		case "cdType":
			this.cdType = value;
			break;
		case "numberOfTracks":
			this.numberOfTracks = Integer.parseInt(value);
			break;
		case "artist":
			this.artist = value;
		case "storageCaseType":
			this.storageCaseType = value;
		default:
			super.updateField(key, value);

		}
	}

}
