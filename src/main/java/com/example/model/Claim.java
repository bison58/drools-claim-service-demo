/**
 * 
 */
package com.example.model;

/**
 * 
 */
public class Claim {
    private double amount;
    private String type;
    private int customerAge;
    private boolean flagged;
    private boolean approved;
    private double discount;


	/**
	 * 
	 */
	public Claim() {
		
	}
	
	
	public Claim(double amount, String type, int customerAge) {
	    this.amount = amount;
	    this.type = type;
	    this.customerAge = customerAge;
	}

	
	public double getAmount() {
		return amount;
	}


	public void setAmount(double amount) {
		this.amount = amount;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public int getCustomerAge() {
		return customerAge;
	}


	public void setCustomerAge(int customerAge) {
		this.customerAge = customerAge;
	}


	public boolean isFlagged() {
		return flagged;
	}


	public void setFlagged(boolean flagged) {
		this.flagged = flagged;
	}


	public boolean isApproved() {
		return approved;
	}


	public void setApproved(boolean approved) {
		this.approved = approved;
	}


	public double getDiscount() {
		return discount;
	}


	public void setDiscount(double discount) {
		this.discount = discount;
	}

}
