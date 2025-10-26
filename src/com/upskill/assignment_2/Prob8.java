package com.upskill.assignment_2;

public class Prob8 {

	/*Write Java Program to display Factorial of Number 7.*/
	
	public static void main(String[] args) {
		int number = 7;
        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;    // 1*2*3*4*5*6*7
        }

        System.out.println("Factorial of " + number + " is: " + factorial);
    }	

	

}
