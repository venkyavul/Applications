package com.atmproject;

import java.util.Random;
import java.util.Scanner;

public class ATMUsers implements ATMOfBankUsers {

	Scanner sc = new Scanner(System.in);

	BankUsers b;

	ATMUsers(BankUsers b) {
		this.b = b;
	}

	@Override
	public void Checkbalance() {
		System.out.println("Available Balance : " + b.getBalance());

	}

	@Override
	public void Withdraw(double amount) {
		if (b.getBalance() < amount || b.getBalance() < 0) {
			System.out.println("Insufficient Balance");
		} else if (amount >= 50000) {
			System.out.println("You cannot withdraw more than 50000");
			System.out.println("Try Again Later....");
		} else {
			b.setBalance(b.getBalance() - amount);
			System.out.println("After Withdrawl Current Balance is: " + b.getBalance());
		}

	}

	@Override
	public void Deposit(double amount) {
		if (amount >= 50000) {
			System.out.println("You cannot Deposit more than 50000");
			System.out.println("Try Again Later...");

		} else {
			b.setBalance(b.getBalance() + amount);
			System.out.println("After Depositing your Balance is: " + b.getBalance());
		}

	}

	@Override
	public void Changepin() {
		System.out.println("Enter Old Pin: ");
		int pin = sc.nextInt();

		if (b.getPin() == pin) {
			System.out.println("Enter new pin:");
			int new_pin = sc.nextInt();

			if (new_pin != pin) {
				System.out.println("Confirm pin:");
				int confirm_pin = sc.nextInt();

				if (new_pin == confirm_pin) {
					b.setPin(confirm_pin);
					System.out.println("Your pin have been changed successfully");
				} else {
					System.out.println("Try again later...");

				}
			} else {
				System.out.println("Your new pin not be your old pin");
				System.out.println("Try again later...");
			}
		} else {
			System.out.println("Incorrect pin");
			System.out.println("Try again later...");
		}

	}

	@Override
	public void Forgetpin() {
		Random r = new Random();
		int i = r.nextInt(1111, 9999);
		System.out.println("Your otp:" + i);
		System.out.println("Enter Otp:");
		int i1 = sc.nextInt();
		if (i == i1) {
			System.out.println("Enter new pin:");
			int new_pin = sc.nextInt();
			
			if (new_pin != b.getPin()) {
				System.out.println("Confirm pin:");
				int confirm_pin = sc.nextInt();
				if (new_pin == confirm_pin) {
					System.out.println("Your pin have been changed successfully");
					b.setPin(confirm_pin);
				} else {
					System.out.println("Your new pin doesn't match with confirm pin");
					System.out.println("Try again later...");
				}
			} else {
				System.out.println("Your new pin should not match with old pin");
				System.out.println("Try again later....");
			}

		} else {
			System.out.println("Your OTP is incorrect");
			System.out.println("Try again later...");
		}


	}


}
