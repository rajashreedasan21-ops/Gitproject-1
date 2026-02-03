package org.demo;

public abstract class Bank {
	public void bankName(String name) {
		System.out.println("bankname is" +name);
	}
	public abstract void bankProfit(int profit);
	public abstract void bankloss(int loss);
	

}
