package com.upskill.assignment_1;

public class Prob1 {
	
	/*A triangle three arms are: 5, 7 and 11 inches.
	 *  Write a method to display the perimeter of triangle in console output.*/
	
	public void trianglePerimeter() {
		int a = 5;
		int b = 7;
		int c = 11;
		int calculateTrianglePerimeter = a+b+c;
		System.out.println(" The perimeter of Triangle 5, 7, 11 is:" +"" +calculateTrianglePerimeter);
		}

	public static void main(String[] args) {
	 
		Prob1 perimeter = new Prob1();
		perimeter.trianglePerimeter();
	}

}
