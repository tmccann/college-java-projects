package glencaldyPackage;

import java.util.LinkedHashMap;

//creates a compact disc from form answers, media fills it fields first then compact disc add its own
public class CompactDisc extends Media {

	private static final long serialVersionUID = 1L;
	// The attributes that only compact disc can create, update and store
	private int runningTime;
	private String cdType;
	private int numberOfTracks;
	private String artist;
	private String storageCaseType;

	/// creates a compact disc from form answers, media fills it fields first then
	/// journal add its own
	public CompactDisc(String stockID, LinkedHashMap<String, String> answers) {

		super(stockID, answers);
		// all form answers are receive as string so we have to parse to int to hold
		// number value
		this.runningTime = Integer.parseInt(answers.get("runningTime"));
		this.cdType = answers.get("cdType");
		// all form answers are receive as string so we have to parse to int to hold
		// number value
		this.numberOfTracks = Integer.parseInt(answers.get("numberOfTracks"));
		this.artist = answers.get("artist");
		this.storageCaseType = answers.get("storageCaseType");
	}

	// identifies the item as a compact disc, as multiple format could share a title
	// tells Form which fields to show when editing
	public String getMediaType() {
		return "cd";
	}

	// selects the attribute that needs to be updated and updates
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
			break;
		case "storageCaseType":
			this.storageCaseType = value;
			break;
		// Attributes that belong to media are passed up to be changed
		default:
			super.updateField(key, value);

		}
	}

	// return string with its type, then Media's shared details, then the compact
	// disc's own fields
	@Override
	public String getDetails() {

		return "[ " + getMediaType() + " " + super.getDetails() + runningTime + " | " + cdType + " | "
				+ Integer.toString(runningTime) + " | " + artist  + " | " + storageCaseType
	}

}
