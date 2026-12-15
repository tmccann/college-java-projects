package glencaldyPackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Catalogue {

	// TreeMap used over has as it keeps the list order in tack
	private TreeMap<String, Media> media;

	public Catalogue() {
		// TreeMap used over has as it keeps the list order in tack
		media = new TreeMap<String, Media>();
	}

	public Media createMedia(String formType, LinkedHashMap<String, String> answers) {
		String stockID = generateID();
		Media newMedia = null;
		switch (formType) {

		case "book":
			newMedia = new Book(stockID, answers);
			break;
		
		case "journal":
			newMedia = new Journal(stockID, answers);
			break;
		
		case "video":
			newMedia = new Video(stockID, answers);
			break;
			
		case "cd":
			newMedia = new CompactDisc(stockID, answers);
			break;
		default:
			System.out.println("unable to add media");
		}
		media.put(stockID, newMedia);
		return newMedia;
	}


	public Media findMedia(String stockID) {
		Media item = media.get(stockID);
		return item;
	}

	private String generateID() {

		String stockID = "S" + String.format("%05d", media.size() + 1);

		return stockID;

	}

	public ArrayList<Media> searchMedia(String searchTerm) {

		ArrayList<Media> searchResult = new ArrayList<Media>();
		for (Media item : media.values()) {

			String currentItem = item.getTitle();
			if (currentItem.contains(searchTerm)) {
				searchResult.add(item);
			}

		}
		return searchResult;
	}
	

	public ArrayList<Media> getAllMedia() {

		return new  ArrayList<Media>(media.values());
	}

	
}