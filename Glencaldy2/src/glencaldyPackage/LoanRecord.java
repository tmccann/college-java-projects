package glencaldyPackage;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

//stores loanId,user and media when a loan is successful 
//loans last for 10 days

public class LoanRecord implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String loanID;
	private User user;
	private Media media;
	private LocalDate startDate;
	private LocalDate returnedDate;

	public LoanRecord(String loanID, User user, Media media) {
		this.loanID = loanID;
		this.user = user;
		this.media = media;
		this.startDate = LocalDate.now();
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
	
	//return date of null mean item is still on loan
	public boolean isOpen() {
		return returnedDate == null;
	}
	
	public LocalDate getStartDate() {
		return startDate;
	}
	
	//calculated not stored  start date  plus 10
	public LocalDate getDueDate() {
		return startDate.plusDays(10);
	}
	
	public LocalDate getReturnDate () {
		return returnedDate;
	}








	
}
