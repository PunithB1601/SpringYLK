package com.ecomm.app.runner;

import java.util.Scanner;

import com.ecomm.app.entity.User;

public class Customer {

	public static void customer(User user) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Login Successful!, Welcome ");
		int choice=0;
		do {
			System.out.println("1. SHOW PRODUCTS");
			System.out.println("2. SEARCH PRODUCT");
			System.out.println("3. UPDATE ACCOUNT");
			System.out.println("4. HOME PAGE");
			
			choice=sc.nextInt();
			switch(choice) {
			case 1: //SHOW PRODUCTS LOGIC
				
			case 2: //SEARCH PRODUCT LOGIC
				
			case 3: //UPDATE ACCOUNT LOGIC
				
			case 4: System.out.println("Back to Home Screen");
			break;
			
			default: System.out.println("Invalid Input:");
			}
			
		}while(choice!=4);
	}
}
