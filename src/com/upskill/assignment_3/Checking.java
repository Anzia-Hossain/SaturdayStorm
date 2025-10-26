package com.upskill.assignment_3;

public class Checking {

	String account_name = "Checking";
    int initial_amount = 20000; 
    int new_dep_amount = 6000;
    int withdrawal_amount = 3000;
	
    
    
   
    public void afterwithdrawal (int withdrawal_amt) {
    	
    	withdrawal_amt = withdrawal_amount;
    	
    	int calculateNewDeposit = (initial_amount + new_dep_amount);
    
    	int calculateWithdrawal = (calculateNewDeposit - withdrawal_amount);
    	
    	
    	System.out.println(calculateWithdrawal);
    	
    }
    
    public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
