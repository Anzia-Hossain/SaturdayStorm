package com.upskill.java_4;

import com.upskill.java_1.MethodType;

public class Polymorphism extends MethodType {
	
	/* polymorphism is the ability of an object to take on many forms. 
	 *-Method overloading (compile time polymorphism / static binding ) same method name with different signature to overload
	 * -Method overridding (runtime polymorphism / dynamic binding) same method name from parent class to override
 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
car(6, "Duel");

//Method Overriding - Runtime polymorphism - dynamic binding
	// Same method name from parent class to override
	
	Polymorphism obj = new Polymorphism();
	obj.annualIncomeVoid();
}
	public void annualIncomeVoid (){
		 int calculateAnnualIncome = hourlyIncome *2000;
		 int rentalIncome = 25000;
         int sidehustle = 25000;
         int bonus = 25000;
         
         int calculateNewAnnualIncome = calculateAnnualIncome + rentalIncome + sidehustle + bonus;
         
         System.out.println("My Annual Income ="+ calculateNewAnnualIncome);
		
		}
	

	
	// Method overloading - compile Time polymorphism - static binding 
	//Same method name with different signature.
 public static void car() {
	 System.out.println("My car is Tesla !");
 }
 public static void car (int seat) {
	 System.out.println("My car is Tesla! It have seat" +seat);
	 }
 
public static void car (String color) {
	System.out.println("My car is Tesla! It have color" + "" +color);
	}

public static void car (int wheel, String motor) {
	System.out.println("My car is Tesla! It has "+ wheel + ""+"wheels"+ ""+"and"+""+ motor + ""+"motor");
}
}
