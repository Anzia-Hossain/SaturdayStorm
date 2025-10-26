package com.upskill.assignment_2;

public class Prob6 {

	/*Write a java program to find the prime number from 1 to 100 and print them.*/
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      System.out.println("Prime numbers from 1 to 100:");
      
      for (int i = 2; i <=100; i++) {// Start from 2, since 1 is not prime number
    	  boolean isPrime = true;
    	  
    	for(int j = 2; j <= i/2; j++) {// check for factors
    		if (i%j == 0) {
    			isPrime = false;
    			break;
    		}
    		
    	}
    	if (isPrime) {
    		System.out.println(i + " ");
    	}
      }
	}

}
