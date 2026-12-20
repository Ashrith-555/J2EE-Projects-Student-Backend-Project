package com.ash.dao;

import java.util.List;

import com.ash.dto.Student;

public interface StudentDao {
	public boolean insertStudent(Student s);
	public boolean updateStudent(Student s);
	public boolean deleteStudent(Student Sid);
    public Student getStudent(String email,String password);
    public Student getStudent(String email,long phone);
    public List <Student> getStudent();

}
