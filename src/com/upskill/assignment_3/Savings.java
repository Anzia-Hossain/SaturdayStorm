package com.upskill.assignment_3;

public class Savings extends Checking{
    String account_name = "Savings";
	int initial_amount = 10000;
    int new_amount = 5000;
	
	
	public int afterDeposit(int init_amt, int new_amt) {
		new_amt = new_amount;
		init_amt = initial_amount;
		int calculateNewDeposit = (initial_amount + new_amount);
		return calculateNewDeposit;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
