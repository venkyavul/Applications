package com.atmproject;

public class BankUsers {

	private long Accountnumber;
	private String HolderName;
	private double Balance;
	private int Pin;
	
	
	public long getAccountnumber() {
		return Accountnumber;
	}
	public void setAccountnumber(long accountnumber) {
		Accountnumber = accountnumber;
	}
	public String getHolderName() {
		return HolderName;
	}
	public void setHolderName(String holderName) {
		HolderName = holderName;
	}
	public double getBalance() {
		return Balance;
	}
	public void setBalance(double balance) {
		this.Balance = balance;
	}
	public int getPin() {
		return Pin;
	}
	public void setPin(int pin) {
		this.Pin = pin;
	}
	BankUsers(){
		
	}
	BankUsers(long Accountnumber,String HolderName,double balance,int pin){
		this.Accountnumber=Accountnumber;
		this.HolderName = HolderName;
		this.Balance = balance;
		this.Pin = pin;
		
	}
	
}
