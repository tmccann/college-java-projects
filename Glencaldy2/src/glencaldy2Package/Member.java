package glencaldy2Package;

import java.util.LinkedHashMap;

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
	public boolean canReserve() {
		if(getMaxBorrow() > 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean isAdmin() {
		
		return false;
	}
	
	@Override
	public String getDetails() {
		return "Member [" + super.getDetails() + dateOfBirth+ " | " + address + " | " + town +
				" | " + postcode + " | "  + telephone;
	}
	
	

}
