package glencaldyPackage;


import java.io.Serializable;
import java.util.LinkedHashMap;


//abstract parent of all types of media holds the share fields( stockId, title publisher and cost price) never created on its own.
//only used to create book, compact disc, journal and video
public abstract  class Media implements Serializable {

	private static final long serialVersionUID = 1L;

	private String stockID;
	private String title;
	private String publisher;
	private double costPrice;

	//fills the share from forms answers each child class adds its own
	public Media(String stockID, LinkedHashMap<String, String> answers) {
		this.stockID = stockID;
		this.title = answers.get("title");
		this.publisher = answers.get("publisher");
		this.costPrice = Double.parseDouble(answers.get("costPrice"));
	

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
	
	public double getCostPrice() {
		return costPrice;
	}
	
	
	
	//updates a shared field by key, child classes fill their own first
	public void updateField(String key, String value) {
		switch(key) {
		case "title":
			this.title = value;
			break;
		case "publisher":
			this.publisher = value;
			break;
		case "costPrice":
			this.costPrice = Double.parseDouble(value);
			break;
		default:
			System.out.println("unknown field " + key);		
		}
	}
	
	//abstract every child uses to return its type
	public abstract String getMediaType();
	//builds the shared part of the display line each child fills in its own fields
		@Override
		public String toString() {

			return stockID+ " ] " + title + " | " + publisher + " | " + String.format("£%.2f", costPrice) + " | ";

		}	
}


