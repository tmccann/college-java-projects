package glencaldyPackage;

import java.util.ArrayList;
import java.util.TreeMap;

public class Catalogue {

	// TreeMap used over has as it keeps the list order in tack
	private TreeMap<String, Media> media;

	public Catalogue() {
		// TreeMap used over has as it keeps the list order in tack
		media = new TreeMap<String, Media>();
	}

	public void addBook(String title, String publisher, int costPrice) {
		String stockID = generateID();
		Media newMedia = new Book(stockID, title, publisher, costPrice);
		media.put(stockID, newMedia);
	}

	public void addVideo(String title, String publisher, int costPrice) {
		String stockID = generateID();
		Media newMedia = new Video(stockID, title, publisher, costPrice);
		media.put(stockID, newMedia);
	}
	
	
	public Media findMedia(String stockID) {
		Media item= media.get(stockID);
		return item;
	}

	private String generateID() {

		String stockID = "S" + String.format("%05d", media.size() + 1);

		return stockID;

	}
	
	public ArrayList<Media> searchMedia(String searchTerm) {
		
		ArrayList<Media> searchResult = new ArrayList<Media>();
		for(Media item : media.values()) {
			
			String currentItem = item.getTitle();
			if(currentItem.contains(searchTerm)) {
				
				searchResult.add(item);
				System.out.println("does contain");
			}	
			
		}
		return searchResult;
	}



}
