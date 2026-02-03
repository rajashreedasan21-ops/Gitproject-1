package org.account;

public class EncapPOJO {
	private int customerId;
	private String password;
	
	
	public void setCustomerId(int customerId) {
		if(customerId==123) {
		this.customerId = 1;
	}else if(customerId==456) {
		this.customerId=1;
	}else if(customerId==789) {
		this.customerId=1;
	}else {
		this.customerId=0;
	}
	}
	public void setPassword(String password) {
		if(customerId==1&&password.equals("alice@123")) {
		this.password = "Alice account Authorised";
	}else if(customerId==1&&password.equals("bob@123")) {
		this.password="bob account authorised";
	}else if(customerId==1&&password.equals("mary@123")) {
		this.password="mary account authorised";
	}else {
		this.password=" Invalid Account";
	}
	}
	public int getCustomerId() {
		if(password.equals("Alice account Authorised")) {
		return 500000;
	}else if(password.equals("bob account authorised")) {
		return 10000;
	}else if(password.equals("mary account authorised")) {
		return 700000;
	}else {
		return 0;
	}
	}
	public String getPassword() {
		return "Thanks for using RVB bank";
	}

}
