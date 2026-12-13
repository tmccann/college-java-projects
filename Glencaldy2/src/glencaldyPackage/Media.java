package glencaldyPackage;

import java.util.LinkedHashMap;

public abstract  class Media {

	// fields
	private String stockID;
	private String title;
	private String publisher;
	private int costPrice;

	public Media(String stockID, LinkedHashMap<String, String> answers) {
		this.stockID = stockID;
		this.title = answers.get("title");
		this.publisher = answers.get("publisher");
		this.costPrice = Integer.parseInt(answers.get("costPrice"));

	}

	public String getStockID() {
		return stockID;
	}
	public String getTitle() {
		return title;
	}
	
	
	public String getPublisher() {
		return publisher;
	}
	
	public int getCostPrice() {
		return costPrice;
	}
	public abstract String getMediaType();
	
}