package com.ash.user;

import java.util.Scanner;

import com.ash.dao.StudentDao;
import com.ash.dao.StudentDaoimp;
import com.ash.dto.Student;

public class Signup {
 public static void signup() {
	 
	 Scanner sc = new Scanner(System.in);

     StudentDao dao = new StudentDaoimp();
     Student s = new Student();
     System.out.println("enter name:");
     s.setName(sc.next());
     System.out.println("enter phone");
     s.setPhone(sc.nextLong());
     System.out.print("Enter email: ");
     s.setEmail(sc.next());
     System.out.print("Enter branch: ");
     s.setBranch(sc.next());
     System.out.print("Enter location: ");
     s.setLocation(sc.next());
     System.out.println("enter the password:");
     String password = sc.next();
     System.out.println("Confirm Password");
     String confirmPassword=sc.next();
     if (password.equals(confirmPassword)) {
    	    s.setPassword(password); 
    	    if (dao.insertStudent(s)) {
    	        System.out.println("signup successfull");
    	    } else {
    	        System.out.println("Signup failed");
    	    }
    	} else {
    	    System.err.println("password mismatch");
    	}
   
     
     
     
 }
}
