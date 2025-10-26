package com.upskill.java_4;

public class Encapsulation {
// Encapsulation used to hide the data using setter and getter method
// Encapsulation is used to protect sensitive data. 
//PMI and PPI data have to encapsulated under the law.
// Rule based integration 	
	private String name = "Anzia";                // Read & Write
	private int mobileNumber = 5682903;           // Retrieve, Read only
	private int ssn = 2793177;                    // Update, write only
	private String username = "Upskill";          // Retrieve, read only
	private String password = "Upskill123";       // Update, write only

	// setter method  - name                     // set the data, write
	
	public void setName (String value) {
		name = value;
	}
	
	// Getter method - name                      // get the data, Read
	
	public String getName() {
		return name;
	}
	
	// Getter method - mobile number
	
	public int getMobilenumber() {
	 return mobileNumber;
		}
	
	// Setter method - to update SSN       
	
	public void setSSN (int xxxx) {
		ssn = xxxx;
	}
	
	// Getter method - retrieve the username, read only. 
	
	public String getUsername () {
		return username;
	}
	
	// Setter method - to update password, write only.
	
	public void setPassword( String x) {
		password = x;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Encapsulation obj = new Encapsulation();
		obj.setName("Anzia");
		System.out.println(obj.getName());
		System.out.println(obj.getMobilenumber());                // print the mobile number. 
		obj.setSSN(2891089);                                     // update the ssn, write only.
		
		obj.setPassword("Upskill12345"); 					    // update the password. 
		System.out.println(obj.getUsername());                  // retrieve the username.
	
		
		
		
	}

	
	

}
