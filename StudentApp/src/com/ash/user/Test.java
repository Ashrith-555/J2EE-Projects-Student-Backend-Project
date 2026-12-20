package com.ash.user;

import java.util.Scanner;

//main class

public class Test {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	while(true) {
		System.out.println("1. Signup");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();
        switch(choice) {
        case 1:
        	Signup.signup();
        	break;
        case 2:
            Login.login();
            break;
        case 3:
        	System.exit(0);
        	break;
        
        default:
        	System.err.println("enter valid choice");
        	
        	
        	
        }
	}
	

	}

}
