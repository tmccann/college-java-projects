package glencaldyPackage;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class LoanRecord implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String loanID;
	private User user;
	private Media media;
	private LocalDate startDate;
	private LocalDate dueDate;
	private LocalDate returnedDate;

	public LoanRecord(String loanID, User user, Media media) {
		this.loanID = loanID;
		this.user = user;
		this.media = media;
		this.startDate = LocalDate.now();
		this.dueDate = startDate.plusDays(10);
	}
	
	
	
	
	public void setReturnDate () {
		
		returnedDate = LocalDate.now();
	}
	
	public Media getMedia() {
		return media;
	}
	
	public String getLoanID() {
		return loanID;
	}
	
	public User getUser() {
		return user;
	}
	public boolean isOpen() {
		return returnedDate == null;
	}
	
	public LocalDate getStartDate() {
		return startDate;
	}
	public LocalDate getDueDate() {
		return dueDate;
	}
	
	public LocalDate getReturnDate () {
		return returnedDate;
	}








	
}
