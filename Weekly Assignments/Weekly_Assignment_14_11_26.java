package Day9;

import java.util.Scanner;

class BankAccount
{
	String accountHolder;
	double balance;
	public BankAccount(String accountHolder, double balance) {
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	
	void withdraw(double amount) throws Exception
	{
		
		System.out.println("Withdraw amount:"+amount);
		
		if(amount>balance)
		{
			throw new Exception("Insufficient balance");
		}
		else if(amount>0)
		{
			double totalbalance=balance-amount;
			System.out.println("Total Balance:"+totalbalance);
		}
		else if(amount<0)
		{
			throw new Exception("Invalid input exception");
		}
	}
	void Accountsdetails()
	{
		System.out.println("Account Holder:"+this.accountHolder+"\nCurrent balance:"+this.balance);
	}
}
public class Weekly_Assignment_14_11_26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter withdraw amount");
			float wd=sc.nextFloat();
			BankAccount b1=new BankAccount("Rahul",10000);
			b1.Accountsdetails();
			b1.withdraw(wd);
			sc.close();
			
		}
		catch(Exception ex) {
			System.out.println(ex.getMessage());
		}
		
		finally
		{
			System.out.println("Transaction process completed");
		}
	}

}
