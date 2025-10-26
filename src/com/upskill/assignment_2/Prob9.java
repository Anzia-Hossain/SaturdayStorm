package com.upskill.assignment_2;

public class Prob9 {
/*Write a program to swap two string variables (Talen, Tech) and display result on the 
     screen.    */
	
	public static void main(String[] args) {
		String str1 = "Talen";
        String str2 = "Tech";

        System.out.println("Before Swap:");
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);

        // Swapping using a temporary variable
        String temp = str1;
        str1 = str2;
        str2 = temp;

        System.out.println("\nAfter Swap:");
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);
    }

	

}
