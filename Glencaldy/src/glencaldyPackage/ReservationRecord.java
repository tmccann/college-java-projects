package glencaldyPackage;

import java.time.LocalDate;

public class ReservationRecord {
	
	private String reservationID;
	private User user;
	private Media media;
	private LocalDate reservationDate;
	private LocalDate fulfilledDate;
	
	public ReservationRecord(String reservationID, User user, Media media) {
		this.reservationID = reservationID;
		this.user = user;
		this.media = media;
		this.reservationDate =  LocalDate.now();

	}
	
	public String getReservationID() {
		return reservationID;
	}
	
	public Media getMedia() {
		return media;
	}
	
	public boolean isOpen() {
		return fulfilledDate == null;
	}

	
	
}
