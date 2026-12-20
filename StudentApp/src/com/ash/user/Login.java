package com.ash.user;

import java.util.List;
import java.util.Scanner;

import com.ash.dao.StudentDao;
import com.ash.dao.StudentDaoimp;
import com.ash.dto.Student;

public class Login {
public static void login() {
	Scanner sc = new Scanner(System.in);
	StudentDao dao = new StudentDaoimp();
	System.out.println("enter the username");
	String email=sc.next();
	System.out.println("enter the password");
	String password= sc.next();
	Student s = dao.getStudent(email, password);
	if(s!=null){
		System.out.println("login successfull");
		while(true) {
			System.out.println("1. View Profile");
			System.out.println("2. Update");
			System.out.println("3. Exit");
			if(s.getSid()==111) {
				System.out.println("4.View all the Students");
				System.out.println("5.Delete Student");
			}
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println(s);
				break;
			case 2:
				Update.update(s);
				break;
			case 3:
				System.exit(0);
				break;
				
			case 4:
				List<Student> al=dao.getStudent();
				for(Student s1: al) {
					System.out.println(s1);
				}
				break;
				
			case 5:
				Delete.delete(s);
				break;
				
			default:
				System.err.println("Enter a valid choice:");
				
			}				
		}
		
	}
	else {
		System.out.println("login failed");
	}
	
	
	
}
}
