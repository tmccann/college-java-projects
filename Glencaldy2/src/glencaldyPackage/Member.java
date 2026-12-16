package glencaldyPackage;
import java.util.LinkedHashMap;


//a type of User for centre members holds the attributes only a member has and passes the shared ones up to User
public class Member extends User {
	
	
	private static final long serialVersionUID = 1L;
	private String dateOfBirth;
	private String  address;
	private String town;
	private String postcode;
	private String telephone;
	
	public Member(String userID, int maxBorrow, LinkedHashMap<String, String> answers) {
	    super(userID,
	            answers.get("firstName"),
	            answers.get("surname"),
	            answers.get("password"),
	            maxBorrow);
	    this.dateOfBirth = answers.get("dateOfBirth");
	    this.address = answers.get("address");
	    this.town = answers.get("town");
	    this.postcode = answers.get("postcode");
	    this.telephone = answers.get("telephone");
	  }


	@Override
	public String getUserType() {
		if(canReserve()) {
			return "full";
		}
		
		return "casual";

	}
	
	@Override
	public boolean isAdmin() {
		
		return false;
	}
	
	//return string with its type, then users shared details, then the members's own fields
	@Override
	public String toString() {
		return "[ " + getUserType() + " "+ super.toString() + dateOfBirth+ " | " + address + " | " + town +
				" | " + postcode + " | "  + telephone;
	}
	
	

}