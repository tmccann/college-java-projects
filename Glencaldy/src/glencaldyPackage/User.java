package glencaldyPackage;

import java.io.Serializable;

public class User implements Serializable{
	//fields
	String firstName;
	String password;
	
	public User(String name,String password) {
		this.firstName = name;
		this.password = password;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	
	public String getsurname() {
		return password;
	}
	
	
	public boolean validatePassword(String typedPassword) {
		
		return typedPassword.equals(password);
	}
		


	
}