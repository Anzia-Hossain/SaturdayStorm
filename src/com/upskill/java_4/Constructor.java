package com.upskill.java_4;

public class Constructor {
	
	/* Constructor is instance of class, method name is same as the class name, java will execute constructor first.
	 * - Constructor cannot be static, final, or override nor void or return type
	 * -Default constructor: a constructor without intialization 
	 * -parameterized constructor: add different signature 
	 * -constructor overloading: different signature 
	 */
	
	int studentage;
	String studentName;
public Constructor (int age) {
	studentage = age;

}

public Constructor (String name) {
	studentName = name;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Constructor obj = new Constructor(25);
System.out.println(obj.studentage);

Constructor obj2 = new Constructor("Anzia");
System.out.println(obj2.studentName);

	}

}
