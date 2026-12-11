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

	//creates the correct media type and returns
	public void addMedia() {
		
	}
	
	public void findMedia() {
		
	}

	private String generateID() {

		String stockID = "S" + String.format("%05d", media.size() + 1);

		return stockID;

	}
	
	



}
