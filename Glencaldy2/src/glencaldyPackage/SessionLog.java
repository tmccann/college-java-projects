package glencaldyPackage;

import java.io.Serializable;
import java.util.TreeMap;

//creates and stores all session records. finds users session record for login history
public class SessionLog implements Serializable {

	private static final long serialVersionUID = 1L;
	//session records
	private TreeMap<String, SessionRecord> sessionRecords;
	
	public SessionLog() {
		
		sessionRecords = new TreeMap<String, SessionRecord>();
		
	}
	
	
	// creates a session with a new ID and returns so it can be used to record logout later
	public SessionRecord addSession(User user) {
		String sessionID = generateID();
	
		SessionRecord newSession  = new SessionRecord(sessionID, user);
		sessionRecords.put(sessionID, newSession);
		return newSession;
		
	}
	
	//only addSession needs it. size() + 1 is safe because sessions are never deleted
	private String generateID() {

		String sessionID = "LG" + String.format("%08d", sessionRecords.size() + 1);

		return sessionID;

	}
	
	public SessionRecord findSession(String sessionID) {
		SessionRecord sessionRecord = sessionRecords.get(sessionID);
		return sessionRecord;
	}
	
	
	//searches record and return any that belong to the user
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