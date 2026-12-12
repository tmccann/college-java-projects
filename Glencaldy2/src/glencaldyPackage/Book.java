package glencaldyPackage;

public class Book extends Media {
	
	private String isbn;
	private String author;
	private String subjectArea;
	private int numberOfPagees;
	
	

	public Book(String stockID, String title, String publisher, int costPrice) {
		super(stockID, title, publisher, costPrice);
	
	}

}
