package serialisationDemoPackage;

import java.io.Serializable;

public class User implements Serializable {
	
	//fields
	String name;
	String password;
	
	
	private static final long serialVersionUID = 1L;
	
	public User(String name, String password) {
		this.name = name;
	    this.password = password;
	}
	

	public String getFirstName() {
		return name;
	}
	
	public String getPassword() {
		return password;
	}

}

