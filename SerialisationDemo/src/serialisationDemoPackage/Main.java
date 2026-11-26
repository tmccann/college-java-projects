package serialisationDemoPackage;

public class Main {

	public static void main(String[] args) {
		
		
		//start 
		UserStore store = new UserStore();
		
		store.addUsers();
		store.saveSerialized();
		store.loadSerialized();
		System.out.println(store.toString());

	}

}
