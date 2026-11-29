package glencaldyPackage;

public class Media {

	// fields
	private String stockID;
	private String title;
	private String publisher;
	private int costPrice;

	public Media(String stockID, String title, String publisher, int costPrice) {
		this.stockID = stockID;
		this.title = title;
		this.publisher = publisher;
		this.costPrice = costPrice;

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
	
}
