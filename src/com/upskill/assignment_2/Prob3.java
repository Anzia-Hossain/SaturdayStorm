package com.upskill.assignment_2;

public class Prob3 {

	/*Write two java functions which will return two different integer values, write a 
     program to compare those numbers and send message that one number is bigger 
     than other. (hints: using if..else)*/
	
	public int function1 (int a) {
	 int num1 = a;
	 return num1;
	}
	public int function2 (int b) {
	int num2 = b;
	return num2;
	}
	
	public static void main(String[] args) {
		
	Prob3 obj = new Prob3 ();
    
	if (obj.function1(3) > obj.function2(2)){
		System.out.println(obj.function1(3) + " " +"is bigger than"+" "+ obj.function2(2));
	}
	else if (obj.function1(3) < obj.function2(2)) {
		System.out.println(obj.function1(3) +" "+"is smaller than"+" "+ obj.function2(2));
	}
	else if (obj.function1(3)>= obj.function2(2)) {
		System.out.println(obj.function1(3) +" "+"is bigger than or equal to"+" "+ obj.function2(2));
	}
	else if (obj.function1(3) <= obj.function2(2)) {
		System.out.println(obj.function1(3) +" "+"is smaller than or equal to"+" "+ obj.function2(2));
	}
	else if (obj.function1(3) == obj.function2(2)) {
		System.out.println(obj.function1(3) +" "+"is same as "+" "+ obj.function2(2));
	}
	else if (obj.function1(3) != obj.function2(2)) {
		System.out.println(obj.function1(3) +" "+ "is not same as " +" "+ obj.function2(2));
	}

	}

}
