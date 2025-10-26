package com.upskill.assignment_1;

public class Prob2 {

	/*A rectangle width and length are: 9 and 13 inches. \
 * Write a method to display the perimeter of rectangle in console output.*/
	
	public void perimeterRectangle() {
		int l = 13;
		int w = 9;
		int calculatePerimeterRectangle = 2*(l+w);
		System.out.println("The perimeter of Rectangle 9 and 13 is: "+""+calculatePerimeterRectangle);
	}
	
	public static void main(String[] args) {
		
		Prob2 perimeter = new Prob2();
		perimeter.perimeterRectangle();

	}

}
