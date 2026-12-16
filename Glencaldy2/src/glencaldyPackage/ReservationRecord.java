package glencaldyPackage;

import java.io.Serializable;
import java.time.LocalDate;

//stores reservation Id,user and media when a reservation is successful 
public class ReservationRecord implements Serializable {

	private static final long serialVersionUID = 1L;
	private String reservationID;
	private User user;
	private Media media;
	private LocalDate reservationDate;
	private LocalDate fulfilledDate;
	
	public ReservationRecord(String reservationID, User user, Media media) {
		this.reservationID = reservationID;
		this.user = user;
		this.media = media;
		////Automatically populate on instance creation
		this.reservationDate =  LocalDate.now();

	}
	
	public String getReservationID() {
		return reservationID;
	}
	
	public Media getMedia() {
		return media;
	}
	
	public LocalDate getreservationDate() {
		return reservationDate;
	}
	
	public boolean isOpen() {
		return fulfilledDate == null;
	}

	public User getUser() {
		return user;
	}
	
	//returns null if reservation still active
	public LocalDate getFulfilled() {
		return fulfilledDate;
	}
	
	//close fulfilled by adding the date it was fulfilled 
	public void setFulfilled() {
		fulfilledDate = LocalDate.now();
	}
	
}