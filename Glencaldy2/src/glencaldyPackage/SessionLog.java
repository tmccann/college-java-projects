package glencaldyPackage;

import java.io.Serializable;
import java.util.TreeMap;

public class SessionLog implements Serializable {

	private static final long serialVersionUID = 1L;
	//session records
	private TreeMap<String, SessionRecord> sessionRecords;
	
	public SessionLog() {
		
		sessionRecords = new TreeMap<String, SessionRecord>();
		
	}
	
	public SessionRecord addSession(User user) {
		String sessionID = generateID();
		// generate a unique ID for a new user
		SessionRecord newSession  = new SessionRecord(sessionID, user);
		sessionRecords.put(sessionID, newSession);
		return newSession;
		
	}
	
	// generate ID private method as only used by ReservationLog
	private String generateID() {

		String sessionID = "S" + String.format("%08d", sessionRecords.size() + 1);

		return sessionID;

	}
	
	public SessionRecord findSession(String sessionID) {
		SessionRecord sessionRecord = sessionRecords.get(sessionID);
		return sessionRecord;
	}
	
	public TreeMap<String, SessionRecord> getAllUserSessions(User user){
		//create treeMao to store records
		TreeMap<String, SessionRecord> records = new TreeMap<String, SessionRecord>();
		for(SessionRecord record: sessionRecords.values()) {
			if(record.getUserSession() == user) {
				records.put(record.getSessionID(), record);
			}
		}
		return records;
	}

}