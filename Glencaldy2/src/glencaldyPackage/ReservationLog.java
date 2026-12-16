package glencaldyPackage;

import java.io.Serializable;
import java.util.TreeMap;



public class ReservationLog implements Serializable {

	private static final long serialVersionUID = 1L;

	//record stored in tree map to preserve order by ID
	private TreeMap<String, ReservationRecord> records;

	public ReservationLog() {

		records = new TreeMap<String, ReservationRecord>();

	}
	
	
	public ReservationRecord addReservation(User user, Media media) {
		String reservationID = generateID();
		// generate a unique ID for a new user
		ReservationRecord newReservation = new ReservationRecord(reservationID, user, media);
		records.put(reservationID, newReservation);
		return newReservation;
	}

	//only addReservation needs it. size() + 1 is safe because sessions are never deleted
	private String generateID() {

		String reservationID = "T" + String.format("%08d", records.size() + 1);

		return reservationID;
	}
	

	public ReservationRecord findRecord(String reservationID) {
		ReservationRecord record = records.get(reservationID);
		return record;
	}
	
	public ReservationRecord getOpenReservations(Media selectedMedia) {
		for (ReservationRecord record : records.values()) {
			if (record.getMedia() == selectedMedia && record.isOpen()) {
				return record;
			}
		}
		return null;
	}

	public boolean isReserved(Media selectedMedia) {

		return getOpenReservations(selectedMedia) != null;
	}

	
}
