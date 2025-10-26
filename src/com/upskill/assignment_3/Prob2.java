package com.upskill.assignment_3;

public class Prob2 {
	
	// 2.Write a java program which will display 5 employee information(name, age, salary and address).	
	
	private String name; 
	private int age;
	private int salary;
	private String address;
	
	
private Prob2 (String name, int age, int salary, String address) {
	this.name = name;
	this.age = age;
	this.salary =salary;
	this.address = address;
	
}

public void displayinfo() {
	System.out.println("Name:"+" "+name);
	System.out.println("Age:"+" "+age);
	System.out.println("Salary"+" "+salary);
	System.out.println("Address:"+" "+address);
	System.out.println("----------------------------");
}
  
public static void main(String[] args) {
	
	Prob2 [] employee = new Prob2 [5];
	employee[0] = new Prob2 ("Ronald", 32, 120000, "245 Broadway Ave");
	employee[1] = new Prob2 ("Jonathan", 26, 110000, "357 Lexington Ave");
	employee[2] = new Prob2 ("Gabbie", 31, 140000, "207 Ocean Parkway");
	employee[3] = new Prob2 ("Maria", 33, 180000, "117 Rochester Ave");
	employee[4] = new Prob2 ("Derek", 29, 150000, "557 Mulberry Rd");	
	
	
	for (int i = 0; i < employee.length; i++) {
		
		System.out.println("Employee"+ " "+(i+1)+ " "+"Details");
		employee[i].displayinfo();

	}
	
	}

}
