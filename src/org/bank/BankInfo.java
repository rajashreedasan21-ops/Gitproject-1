package org.bank;
import org.account.AxisBankInfo;

public class BankInfo extends AxisBankInfo{
	private void saving() {
		System.out.println("saving amount is" +2000);
	}
	private void fixed() {
		System.out.println("fixed amount is" +3000);
	}
public static void main(String[] args) {
	BankInfo b=new BankInfo();
	b.savingAccount();
	b.saving();
	b.fixed();
}

}
	

