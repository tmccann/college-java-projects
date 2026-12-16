package glencaldyPackage;

import java.io.Serializable;
import java.util.TreeMap;


//creates and stores all reservation records, searchable by id and media
public class ReservationLog implements Serializable {

	private static final long serialVersionUID = 1L;

	//record stored in tree map to preserve order by ID
	private TreeMap<String, ReservationRecord> records;

	public ReservationLog() {

		records = new TreeMap<String, ReservationRecord>();

	}

	// creates a reservation with new id, returned so user gets reservation number
	public ReservationRecord addReservation(User user, Media media) {
		String reservationID = generateID();

		ReservationRecord newReservation = new ReservationRecord(reservationID, user, media);
		records.put(reservationID, newReservation);
		return newReservation;
	}

	//only addReservation needs it. size() + 1 is safe because reservations are never deleted
	private String generateID() {

		String reservationID = "R" + String.format("%08d", records.size() + 1);

		return reservationID;
	}

	
	//finds the items open reservation or null if not reserved (can only be one per item)
	public ReservationRecord getOpenReservations(Media selectedMedia) {
		
		for (ReservationRecord record : records.values()) {
			
			if (record.getMedia() == selectedMedia && record.isOpen()) {
				return record;
			}
		}
		return null;
	}
	
	//only returns true or false used for the reserve status in search results
	public boolean isReserved(Media selectedMedia) {

		return getOpenReservations(selectedMedia) != null;
	}

	
}
