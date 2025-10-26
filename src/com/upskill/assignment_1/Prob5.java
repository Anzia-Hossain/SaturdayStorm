package com.upskill.assignment_1;

public class Prob5 {

	/*Write a java program which will display name and guestimated age of every students in your class.
 * (write separate method for every student).
*/
	public void student1 (String name, int age) {
	
	System.out.println(name+""+","+""+age);
	}
	
	public void student2 (String name, int age) {
	
	System.out.println(name+""+","+""+age);
	}
	
	public void student3 (String name, int age ) {

	System.out.println(name+""+","+""+age);	
	}
	
	public void student4 (String name, int age) {
	
	System.out.println(name+""+","+""+age);	
	}
	public static void main(String[] args) {
		Prob5 student = new Prob5();
        student.student1("Shahin", 33);
        student.student2("Opy", 27);
        student.student3("Sabiha", 35);
        student.student4("Anzia", 25);
	}

}
