package glencaldyPackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.TreeMap;

//holds every media item and only place new ones can be created
public class Catalogue implements Serializable {

	private static final long serialVersionUID = 1L;

	// keep items order by id so item come out in order
	private TreeMap<String, Media> media;

	public Catalogue() {
		//starts empty media is added through create media
		media = new TreeMap<String, Media>();
	}
	

    // builds the right type of media from the form answers, gives it an ID,
    // stores it and returns it so the caller can confirm what was added.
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
			// safety net only media types are hard code  
			System.out.println("unable to add media");
			return null;
		}
		media.put(stockID, newMedia);
		return newMedia;
	}

	//returns media object or null
	public Media findMedia(String stockID) {
		Media item = media.get(stockID);
		return item;
	}

	
	//generates an unique id using the size of media map + 1 as nothing is deleted this is safe
	private String generateID() {

		String stockID = "S" + String.format("%05d", media.size() + 1);

		return stockID;

	}

	// returns any media containing the search term in the title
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
	
	
	// return the individual items in a list not access to where they are stored
	public ArrayList<Media> getAllMedia() {

		return new  ArrayList<Media>(media.values());
	}

}