package com.ash.user;

import java.util.Scanner;

import com.ash.dao.StudentDao;
import com.ash.dao.StudentDaoimp;
import com.ash.dto.Student;



public class Update {

	public static void update(Student s) {
		Scanner sc = new Scanner(System.in);
		StudentDao st = new StudentDaoimp();
		
		System.out.println("Enter name:");
		s.setName(sc.next());
		
		System.out.println("Enter branch:");
		s.setBranch(sc.next());
		
		System.out.println("Enter location:");
		s.setLocation(sc.next());
		
		if(st.updateStudent(s)) {
			System.out.println("Updated successfull...");
		}
		else {
			System.out.println("Unable to update..");
		}
		
		
	}
}
