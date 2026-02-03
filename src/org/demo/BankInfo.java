package org.demo;

public class BankInfo extends Bank{

	@Override
	public void bankProfit(int profit) {
		System.out.println("bank profit is" + profit);
		
	}

	@Override
	public void bankloss(int loss) {
         System.out.println("bank loss is" + loss);
		
	}
	public static void main(String[] args) {
		BankInfo b=new BankInfo();
		b.bankProfit(250000);
		b.bankloss(1000000);
		b.bankName("hdfc");
	}

}
