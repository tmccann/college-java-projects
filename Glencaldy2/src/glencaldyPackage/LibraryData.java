package glencaldyPackage;

import java.io.Serializable;


//holds everything that get saved (users,stock,loans,reservations and session) as one object ensure link between classes survive

public class LibraryData implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private UserRegister register;
	private Catalogue catalogue;
	private LoanLog loanLog;
	private ReservationLog reservationLog;
	private SessionLog sessionLog;

	public LibraryData() {
		register = new UserRegister();
		catalogue = new Catalogue();
		loanLog = new LoanLog();
		reservationLog = new ReservationLog();
		sessionLog = new SessionLog();
	}

	public UserRegister getRegister() {
		return register;
	}

	public Catalogue getCatalogue() {
		return catalogue;
	}

	public LoanLog getLoanLog() {
		return loanLog;

	}

	public ReservationLog getReservationLog() {
		return reservationLog;

	}

	public SessionLog getSessionLog() {
		return sessionLog;

	}

}
