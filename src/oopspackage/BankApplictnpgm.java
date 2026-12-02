package oopspackage;

import java.util.Scanner;

interface  Bank
{
	public void accounttDetails();
	public void withdraw();
	public void deposit();
	public void balance();
}
class SBI implements Bank
{
	Scanner sc=new Scanner(System.in);
	
	int balance=100000;
	int acno;
	int deposit;
	int withdraw;
	String bankName="SBI";
	
	@Override
	public void accounttDetails() {
		System.out.println("Enter the account number ");
		acno=sc.nextInt();
		System.out.println("Your account details : "+" "+acno+" "+bankName+" "+"Balane= "+balance);
		
	}
	@Override
	public void withdraw() {
		System.out.println("Enter the  amountfor withdrawal: ");
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("Your final balance is :"+balance);
		
	}
	@Override
	public void deposit() {
	System.out.println("Enter the amount for deposit");
	deposit=sc.nextInt();
	balance =balance +deposit;
	System.out.println("Your final balance is :"+balance);
		
	}
	@Override
	public void balance() {
		System.out.println("Your final balance is :"+balance);
		
	}
}

public class BankApplictnpgm {

	public static void main(String[] args) {
		SBI ob=new SBI();
		ob.accounttDetails();
		ob.balance();
        ob.deposit();
        ob.withdraw();
	}

}
