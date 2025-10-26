package com.upskill.assignment_1;

public class Prob3 {
	
/* A function which returns the multiply value of a and b where a = 9 and b = 11.    
 *   Write a program which will display addition of a +b + function returns value.*/
	
	int a = 9;
	int b = 11;
	
	public int function(int num1, int num2) {
		a = num1;
		b = num2;
		int multiply = num1*num2;
		return multiply;
		}
	
	public static void main(String[] args) {
		Prob3 addition = new Prob3();
		System.out.println("The addition of a+b+function is:"+""+(addition.a+addition.b+addition.function(9, 11)));

	}

}
