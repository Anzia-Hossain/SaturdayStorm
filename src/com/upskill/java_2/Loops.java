package com.upskill.java_2;

public class Loops {
/*
 * Type of Loops 
 * 1. For loop
 * 2. While loop
 * 3. Do while loop
 * 4. Infinite loop */
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        practiceForLoop();
        practiceWhileloop();
        practiceDowhileloop();
        practiceNestedForLoop ();
	}
	
	public static void practiceForLoop(){ // For loop - Do again and again upto upper limit
		                                         // Initialize the variable
		                                         // Setting lower limit, upper limit, Increment or Decrement
		                                         // Statement
		int i;
		for (i =1; i <= 10; i++){
			System.out.println("For loops number="+ i);
		}
	}
   public static void practiceWhileloop (){        // While loop - do again and again upto condition match
	                                               // Initialize the variable
	                                               // Setting Condition
	                                               // Statement
	                                               // Increment or decrement
	   int i = 1;
	   while (i<=0){
		   System.out.println("While loops number =" + i);
		   i++;
	   }
   }
	   
	   // Do while loop                              // Do while loop - do action then match condition
	                                                 // Initialize the variable
	                                                 // Statement 
	                                                 // Increment or decrement
	                                                 // Checking condition
	   public static void practiceDowhileloop(){
		   int i = 1;
		   do {
			   System.out.println("Do while Loops number ="+ i);
			   i++;
		   } while (i<=10);
		   
	   }
	                                                                                    // Infinite loop - never ending loop.
	                                                                                   // Initialize the variable
	                                                                                   // Setting no upper limit
	                                                                                   // Statement
	   // Infinite Loop
		   
		   public static void practiceInfiniteLoop(){
			   int i = 1;
			   for (i=1;;i++)
			   {
				   System.out.println("Infinite loops number:"+ i);
			   }
		   
		   
	   }
	  // nested loop 
		   public static void practiceNestedForLoop (){                  // loop 2 statement
			                                                             // loop 1 statement
			   int i;
			   int j;
			   for(i=1; i <=10; i++){
				   for (j =1; j <=10; j++){
				   int multiplicationTable = i*j;
				   System.out.print(multiplicationTable + " ");
			   }
			   System.out.println(" ");
		   }
		}}
		   
		   
	   
   

