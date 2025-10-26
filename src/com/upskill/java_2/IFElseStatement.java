package com.upskill.java_2;

public class IFElseStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int age = 15;
		
		if (age < 13){
	System.out.println("You are Childern");
} else if (age>=13 && age < 18){
	
	System.out.println("You are a Teenager");
}
else if (age>=60){
	if (age >100) {
		System.out.println("You are a Champion!");
	}
	else {System.out.println("You are a Senior");
	}
}
		else {
	System.out.println("You are Adult");
}
	}

	

}
