package glencaldyPackage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;

//creates a video from form answers, media fills it fields first then video add its own
public class Video extends Media {

	private static final long serialVersionUID = 1L;

	private int runningTime;
	private String videoFormat;
	private String genre;
	private String storageCaseType;

	/// creates a video from form answers, media fills it fields first then journal
	/// add its own
	public Video(String stockID, LinkedHashMap<String, String> answers) {
		super(stockID, answers);
		// all form answers are receive as string so we have to parse to int to hold
		// number value
		this.runningTime = Integer.parseInt(answers.get("runningTime"));
		this.videoFormat = answers.get("videoFormat");
		this.genre = answers.get("genre");
		this.storageCaseType = answers.get("storageCaseType");
	}

	// identifies the item as a journal, as multiple format could share a title
	// tells Form which fields to show when editing
	public String getMediaType() {
		return "video";
	}

	@Override
	public void updateField(String key, String value) {
		switch (key) {
		case "runningTime":
			this.runningTime = Integer.parseInt(value);
			break;
		case "videoFormat":
			this.videoFormat = value;
			break;
		case "genre":
			this.genre = value;
			break;
		case "storageCaseType":
			this.storageCaseType = value;
			// Attributes that belong to media are passed up to be changed
		default:
			super.updateField(key, value);

		}
	}

	// return string with its type, then Media's shared details, then the video's
	// own fields
	@Override
	public String getDetails() {

		return "[ " + getMediaType() + " " + super.getDetails() + runningTime + " | " + videoFormat + " | " + genre
				+ " | " + storageCaseType;
	}
}
