package com.upskill.assignment_2;

public class Prob4 {
	
	/*Write a for loop upto 500 which will increase the value double every time.*/
	
	public void forLoop() {
		
		for(int i = 1; i<= 500; i=i*2) {
			
			System.out.println(i + " ");
			
		}System.out.print(" ");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Prob4 obj = new Prob4 ();
      obj.forLoop();
	}

}
