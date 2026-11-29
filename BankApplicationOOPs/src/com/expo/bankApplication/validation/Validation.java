package com.expo.bankApplication.validation;

import java.util.Scanner;

public class Validation {

	public static long getAccountNumber() {
		long accountNumber = (long) (Math.random() * Math.pow(10, 12));
		return accountNumber;

	}

	public static long getContactNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Contact Number :");
		long contactNumber = sc.nextLong();
		if (contactNumber > 6000000000l && contactNumber < 10000000000l) {
			return contactNumber;
		} else {
			System.out.println("Invalid Contact Number");
			System.out.println("Enter Correct Number"); 
			return getContactNumber();
		}

	}
	
	public static long getAdhaarNumber() {
		Scanner sc= new Scanner(System.in);
		long adharNumber=sc.nextLong();
		if(adharNumber>10000000000l && adharNumber<1000000000000l) {
			return adharNumber;
		}
		else {
			System.out.println("Invalid AadharNumber plz enter 12 digit adharNumber");
			return getAdhaarNumber();
		}
	}
	
	public static double accountOpeningBalance() {
		Scanner sc=new Scanner(System.in);
		double balance=sc.nextDouble();
		if(balance>999) {
			return balance;
		}else {
			System.out.println("Account Opening balanace Should Be Minimum 1000 rs...");
			return accountOpeningBalance();
		}
	}
	

}
