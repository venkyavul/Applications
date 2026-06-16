package com.atmproject;

import java.util.Scanner;



public class MainClass {

	    static Scanner sc = new Scanner(System.in);
	    
		static BankUsers b = new BankUsers(123456789,"Venky",47000,7143);
		static BankUsers b1 = new BankUsers(789456123,"Srinu",27000,1234);
		static BankUsers b2 = new BankUsers(123987456,"Ramesh",15000,4567);
		static BankUsers b3 = new BankUsers(987654321,"Ravi",10000,4321);
		
		static BankUsers arr[] = {b,b1,b2,b3};
		
		
		public static void main(String[] args) {
			System.out.println("Enter account number:");
			long num = sc.nextLong();
			BankUsers current_user = null;

			for (int i = 0; i < arr.length; i++) {

				if (num == arr[i].getAccountnumber()) {
					System.out.println("Welcome to the Banking "+arr[i].getHolderName()) ;

					System.out.println("Your account number is :" + arr[i].getAccountnumber());
					System.out.println("Enter your pin :");
					int p1 = sc.nextInt();
					if (p1 == arr[i].getPin()) {
						System.out.println("You have logged in successfully");
						
						current_user = arr[i];
//						System.out.println(current_user.toString());
						break;
					} else {
						System.out.println("You have entered wrong pin");
						System.out.println("Try again later...");
						System.exit(0);
						break;
					}
				}
			}

			ATMOfBankUsers m = new ATMUsers (current_user );

			int num1;
			do {

				System.out.println("Choose among the following options:");
				System.out.println("1.Check Balance:");
				System.out.println("2.Withdrawl");
				System.out.println("3.Deposit");
				System.out.println("4.Change pin");
				System.out.println("5.Forget pin");
				int option = sc.nextInt();
				switch (option) {
				case 1:
					m.Checkbalance();
					break;
				case 2:
					System.out.println("Enter amount to withdraw:");
					double amo = sc.nextInt();
					m.Withdraw(amo);
					break;
				case 3:
					System.out.println("Enter amount to deposit:");
					double amou = sc.nextInt();
					m.Deposit(amou);
					break;
				case 4:
					m.Changepin();
					break;
				case 5:
					m.Forgetpin();
					break;
				default:
					System.out.println("Invalid option");
					break;
				}
				
				
				System.out.println("Do you want to continue:(yes:1):(no:0)");
				System.out.println("---------------------------------------------");
//				Scanner s=new Scanner(System.in);
		
				num1 = sc.nextInt();
			} while (num1==1);

		}


		


}
