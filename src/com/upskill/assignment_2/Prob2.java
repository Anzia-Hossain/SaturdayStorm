package com.upskill.assignment_2;

public class Prob2 {
	
	/* A school conducts a 100 mark exam for its student and grades them as follows:
 	Grade:
 		Grade A: Marks>=90
 		Grade B: Marks>=80-89
 		Grade C: Marks>=70-79
 		Grade D: Marks>=60-69 AND FAIL THEM WHO HAS <60

     Write a java program to calculate the grade for a student in a method passing 
     parameter for grade to display every grade type, using if..else statement.*/
	
	public void calculateGrade(int grade){
		int Marks = grade;
		
		if (Marks>=90) {
			System.out.println("Student receives  A for" + " " + ""+ grade);
			}
		else if (Marks>=80 && Marks<=89) {
			System.out.println("Student receives  B for" + " " + ""+ grade);
		}
		else if (Marks>= 70 && Marks<=79) {
			System.out.println("Student receives  C for" + " " + ""+grade);
		}
		else if (Marks>= 60 && Marks<=69) {
			System.out.println("Student receives  D for" + " " + ""+grade);
		}
		else if( Marks<60) {
			System.out.println("Student Fail for" + " " + "" +grade);
		}
		
		
		
	}
	public static void main(String[] args) {
		Prob2 Grade = new Prob2 ();
		Grade.calculateGrade(99);
        Grade.calculateGrade(87);
        Grade.calculateGrade(75);
        Grade.calculateGrade(65);
        Grade.calculateGrade(59);
	}

}
