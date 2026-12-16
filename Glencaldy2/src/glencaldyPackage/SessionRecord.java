package glencaldyPackage;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;


//stores when a user logs in and out 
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
		//Automatically populate on instance creation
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
	
	//null until user logs out, so null reply mean user is still active
	public LocalTime getLogOutTime() {
		return logOutTime;
	}
	
	public void setLogOutTime() {
		this.logOutTime = LocalTime.now();
	}
	
	
}