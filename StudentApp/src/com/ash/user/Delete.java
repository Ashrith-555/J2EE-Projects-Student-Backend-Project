package com.ash.user;

import java.util.Scanner;
import com.ash.dao.StudentDao;
import com.ash.dao.StudentDaoimp;
import com.ash.dto.Student;

public class Delete {
    public static void delete(Student s) {
        Scanner sc = new Scanner(System.in);
        StudentDao st = new StudentDaoimp();

        System.out.println("Enter the Student Sid to delete:");
        s.setSid(sc.nextInt());

        if (st.deleteStudent(s)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Unable to delete. Student ID not found.");
        }
    }
}
