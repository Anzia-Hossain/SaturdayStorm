package com.upskill.assignment_1;

public class Prob4 {
	/*A function returns 30, another function returns 50.
	 *  Write a java program which will display subtraction value from bigger number to smaller.*/
	
	int a = 30;
	int b = 50;
	public int function1(int num1) {
		a = num1;
		return a;
	}
	
	public int function2 (int num2) {
		b = num2;
		return b;
	}

	public static void main(String[] args) {
		Prob4 number = new Prob4 ();
	    int subtraction = number.b - number.a;
	    System.out.println("The substraction of 50 and 30 is:"+""+subtraction);

	}

}
