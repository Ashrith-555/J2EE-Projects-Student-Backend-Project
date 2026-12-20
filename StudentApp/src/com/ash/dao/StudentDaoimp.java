package com.ash.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ash.connectors.Connect;
import com.ash.dto.Student;

public class StudentDaoimp  implements StudentDao{
	Connection conn=null;
	public StudentDaoimp() {
		conn=Connect.getConnect();
	}
	@Override
	public boolean insertStudent(Student s) {
		try {
			String query = "INSERT INTO student_app VALUES(0,?,?,?,?,?,?,SYSDATE())";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, s.getName());
			 ps.setLong(2, s.getPhone());
	         ps.setString(3, s.getEmail());
	         ps.setString(4, s.getBranch());
	         ps.setString(5, s.getLocation());
	        ps.setString(6, s.getPassword());
	        int res=ps.executeUpdate();
	        if(res>0) {
	        	 System.out.println("Student inserted successfully");
	        	return true;
	        }
	        else {
	        	return false;
	        }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean updateStudent(Student s) {
		  String query="update student_app set name=? branch=? location=? where Sid=?";
		  PreparedStatement ps=null;
		  ResultSet rs=null;
		try {
			ps=conn.prepareStatement(query);
			ps.setString(1, s.getName());
		    ps.setString(2, s.getBranch());
			ps.setString(3, s.getLocation());
			  
			int rowsAffected=ps.executeUpdate();
			if(rowsAffected>0) {
				System.out.println("record updated successfully");
			}
			else {
				System.out.println("not updated");
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return false;
	}

	 @Override
	    public boolean deleteStudent(Student s) {
	        String query = "DELETE FROM student_app WHERE Sid = ?";
	        try (PreparedStatement ps = conn.prepareStatement(query)) {
	            ps.setInt(1, s.getSid());
	            int res = ps.executeUpdate();
	            return res > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return false;
	    }


	@Override
	public Student getStudent(String email, String password) {
		Student s = null;
		
		try {
            String query = "SELECT * FROM student_app WHERE email=? AND Password=?";

            PreparedStatement ps = conn.prepareStatement(query);
            

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
            	s=new Student();
            	s.setSid(rs.getInt("Sid"));
            	s.setName(rs.getString("Sname"));
            	s.setPhone(rs.getLong("phone"));
            	s.setEmail(rs.getString("email"));
            	s.setBranch(rs.getString("branch"));
            	s.setLocation(rs.getString("location"));
            	s.setPassword(rs.getString("password"));
            }

          
        } catch (SQLException e) {
            e.printStackTrace();
        }
		return s;
    }
		
		
	

	@Override
	public Student getStudent(String email, long phone) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Student> getStudent() {
		String query="select * from student_app where Sid!=1";
		PreparedStatement ps=null;
		Student s=null;
		ResultSet rs=null;
		ArrayList<Student> al = new ArrayList<Student>();
		try {

        ps = conn.prepareStatement(query);
        rs=ps.executeQuery();
        while(rs.next()) {
        	s=new Student();
        	s.setSid(rs.getInt("Sid"));
        	s.setName(rs.getString("Sname"));
        	s.setPhone(rs.getLong("phone"));
        	s.setEmail(rs.getString("email"));
        	s.setBranch(rs.getString("branch"));
        	s.setLocation(rs.getString("location"));
        	s.setPassword(rs.getString("password"));
        	s.setDate(rs.getString("date"));
        	al.add(s);
        	
        }
            

          
        } catch (SQLException e) {
            e.printStackTrace();
        }
		return al;
	}

}
