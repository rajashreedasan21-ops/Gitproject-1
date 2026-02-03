package org.account;

public class EncapEmploy {
	private String employeeName;
	private int employeeId;
	
	

	public String getEmployeeName() {
		return employeeName;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeName(String employeeName) {
		if(employeeName.equals("harish")) {
		this.employeeName ="login successful";
		}else if(employeeName.equals("kayal")) {
			this.employeeName = "login successful";
		}else {
			this.employeeName="invalid user";
		}
	
	}
	public void setEmployeeId(int employeeId) {
		if(employeeId==1234) {
		this.employeeId = 1;
	}else if(employeeId==5678) {
		this.employeeId =1;
	}else {
		this.employeeId=0;
	}
	
	

}
}