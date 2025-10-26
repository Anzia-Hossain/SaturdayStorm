package com.upskill.java_1;

public class MethodType extends Variables{
/* 3 types of Method:
 * 
 * 1. Void Method
 * 2. Static Method
 * 3. Return Type Method */
	
public static int hourlyIncome = 65;	
	
public static void main(String[] args) {
	MethodType obj = new MethodType();
	obj.annualIncomeVoid();
	weeklyIncomeStatic();
	System.out.println("My Weekly Income =" +obj.monthlyIncomeReturn());
	System.out.println("My Monthly Income =" + obj.nameReturn());
	System.out.println("My yearly Salary =" + obj.salaryReturn(55));
	
	
	}
// Void Method
// does require an object to call the non-static method

	public void annualIncomeVoid (){
	 int calculateAnnualIncome = hourlyIncome *2000;
	 System.out.println("My Annual Income ="+ calculateAnnualIncome);

	
	}
	// Static Method
	// doesn't require an object to call the static method
	
	public static void weeklyIncomeStatic() {
		int calculateWeeklyIncome = hourlyIncome * 40;
		System.out.println("My weekly Income =" +calculateWeeklyIncome);
		
	}
	
	//Return Type Method 
	
	public int monthlyIncomeReturn (){
		int calculateMonthlyIncome = hourlyIncome *40;
		return calculateMonthlyIncome;
	}
	
	//Return Type Method
	
	public String nameReturn(){
		String name = "Anzia";
		return name;
	}
	
	public int salaryReturn (int hourlyRate){
		int yearlySalary = hourlyRate * 2000;
		return yearlySalary;
	}
}
