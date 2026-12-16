package glencaldyPackage;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.concurrent.Flow.Publisher;

public abstract  class Media implements Serializable {

	private static final long serialVersionUID = 1L;

	// fields
	private String stockID;
	private String title;
	private String publisher;
	private int costPrice;

	public Media(String stockID, LinkedHashMap<String, String> answers) {
		this.stockID = stockID;
		this.title = answers.get("title");
		this.publisher = answers.get("publisher");
		this.costPrice = (int) Math.round(Double.parseDouble(answers.get("costPrice")) * 100);
	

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
	
	public String getDetails() {

		return stockID+ " ] " + title + " | " + publisher + " | " + costPrice + " | ";

	}
	
	public void updateField(String key, String value) {
		switch(key) {
		case "title":
			this.title = value;
			break;
		case "publisher":
			this.publisher = value;
			break;
		case "costPrice":
			this.costPrice = Integer.parseInt(value);
			break;
		default:
			System.out.println("unknown field " + key);		
		}
	}
	public abstract String getMediaType();
	
}

