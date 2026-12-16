package glencaldyPackage;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.TreeMap;

//creates and stores all loan records, searchable able by media and user 

public class LoanLog implements Serializable {

	private static final long serialVersionUID = 1L;
	
	
	
	private TreeMap<String, LoanRecord> loanRecords;
	
	public LoanLog() {
	
		loanRecords = new TreeMap<String, LoanRecord>();
		
	}
	
	
	// creates a loan with a new ID, stores it and returns it so controller can display due date
	public LoanRecord addLoan(User user, Media media )  {
		String loanID = generateID();
		
		LoanRecord newLoan = new LoanRecord(loanID, user, media);
		loanRecords.put(loanID, newLoan);
		return newLoan;
		
	}
	
	//only addLoan needs it. size() + 1 is safe because loans are never deleted
	private String generateID() {

		String loanID = "L" + String.format("%08d", loanRecords.size() + 1);

		return loanID;

	}
	
	//find open loan for item (item can only have 1 open loan), returns null if item not out on loan
	public LoanRecord getOpenLoanForItem(Media selectedMedia) {
		for (LoanRecord record : loanRecords.values()) {
			if (record.getMedia() == selectedMedia && record.isOpen()) {
				return record;
			}
		}
		return null;
	}
	
	//searches records for user and no returned date
	public ArrayList<LoanRecord> getAllOpenLoans(User user){

        ArrayList<LoanRecord> openLoans = new ArrayList<LoanRecord>();
        
        for(LoanRecord record : loanRecords.values()){
            if(record.getUser() == user &&  record.isOpen()) {
                openLoans.add(record);
            }
        }
        return openLoans;
    }
	
	//return all records containing requested user
	public ArrayList<LoanRecord> getAllLoans(User user){
		 ArrayList<LoanRecord>  records =new ArrayList<LoanRecord>();
		
		 for(LoanRecord record: loanRecords.values()) {
			if(record.getUser() == user) {
				records.add(record);
			}
		}
		return records;
	}
	
	//only returns true or false used for the loan status in search results
	public boolean isLoaned(Media selectedMedia) {

		return getOpenLoanForItem(selectedMedia) != null;
	}
	
	


}
