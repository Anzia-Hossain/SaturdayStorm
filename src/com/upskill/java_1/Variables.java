package com.upskill.java_1;

public class Variables {
// variables in Java

//Global or Instance variable - is declared in class level, but outside the method, constructor, and block
//Static variable - variables belong to class and don't required creating object
//Local variable - variables declared in methods
//Method parameter - variables used as method parameter.

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 Variables obj = new Variables();
 obj.NJ();
 obj.NY("Queens");
 obj.CT();
 
 System.out.println(region);
 System.out.println(obj.country);
	}
 String country = "USA";
 static String region = "North America";
 
 public void NJ (){
	 String city = "Paterson";
	 System.out.println(city);
	 System.out.println(country);
 }
 
 public void NY (String county){
	 String city = "Jackson Heights";
	 System.out.println(city);
	 System.out.println(country);
	 System.out.println(county);
 }
 
 public void CT (){
	 String city = "Hartfort";
	 System.out.println(city);
	 System.out.println(country);
	 
 }
}
