package glencaldyPackage;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class SessionRecord implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String sessionID;
	private User user;
	private LocalDate logInDate;
	private LocalTime logInTime;
	private LocalTime logOutTime;
	
	public SessionRecord(String sessionID ,User user) {
		
		this.sessionID = sessionID;
		this.user = user;
		this.logInDate = LocalDate.now();
		this.logInTime = LocalTime.now();

	}
	
	
	public String getSessionID() {
		return sessionID;
	}
	
	public User getUserSession() {
		return user;
	}
	public LocalDate getLogInDate() {
		return logInDate;
	}
	

	public LocalTime getLogInTime() {
		return logInTime;
	}
	
	public LocalTime getLogOutTime() {
		return logOutTime;
	}
	
	public void setLogOutTime() {
		this.logOutTime = LocalTime.now();
	}
	
	
}