package glencaldyPackage;

import java.time.LocalDate;

public class ReservationRecord {
	
	private String reservationID;
	private User user;
	private Media media;
	private LocalDate reservationDate;
	private LocalDate fufilledDate;
	
	public ReservationRecord(String reservationID, User user, Media media) {
		this.reservationID = reservationID;
		this.user = user;
		this.media = media;
		this.reservationDate =  LocalDate.now();

	}
	
	public String  getReservationID() {
		return reservationID;
	}
}
