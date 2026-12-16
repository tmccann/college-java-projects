package glencaldyPackage;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.TreeMap;

public class LoanLog implements Serializable {

	private static final long serialVersionUID = 1L;
	
	
	
	private TreeMap<String, LoanRecord> loanRecords;
	
	public LoanLog() {
	
		loanRecords = new TreeMap<String, LoanRecord>();
		
	}
	
	public LoanRecord addLoan(User user, Media media )  {
		String loanID = generateID();
		
		LoanRecord newLoan = new LoanRecord(loanID, user, media);
		loanRecords.put(loanID, newLoan);
		return newLoan;
		
	}
	
	
	private String generateID() {

		String loanID = "L" + String.format("%08d", loanRecords.size() + 1);

		return loanID;

	}
	
	public LoanRecord getOpenLoanForItem(Media selectedMedia) {
		for (LoanRecord record : loanRecords.values()) {
			if (record.getMedia() == selectedMedia && record.isOpen()) {
				return record;
			}
		}
		return null;
	}
	
	public ArrayList<LoanRecord> getAllOpenLoans(User user){
		
		ArrayList<LoanRecord> openLoans = new ArrayList<LoanRecord>();
		for(LoanRecord record : loanRecords.values()){
			openLoans.add(record);
		}
		return openLoans;
	}
	
	public ArrayList<LoanRecord> getAllLoans(User user){
		 ArrayList<LoanRecord>  records =new ArrayList<LoanRecord>();
		for(LoanRecord record: loanRecords.values()) {
			if(record.getUser() == user) {
				records.add(record);
			}
		}
		return records;
	}
	
	public boolean isLoaned(Media selectedMedia) {

		return getOpenLoanForItem(selectedMedia) != null;
	}
	
	


}
