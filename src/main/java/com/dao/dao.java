package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.pojo.Student;

public class dao {

//	public void insertData(Student std) throws Exception {
//		Class.forName("com.mysql.cj.jdbc.Driver");
//		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1390", "root", "root");
//		PreparedStatement ps = c.prepareStatement("insert into student(stud_id,name,city)values(?,?,?)");
//		ps.setInt(1, std.getId());
//		ps.setString(2, std.getName());
//		ps.setString(3, std.getCity());
//		int checked = ps.executeUpdate();
//		if (checked > 0) {
//			System.out.println("Inserted ... !");
//		} else {
//			System.out.println("Fail ");
//		}
////		c.commit();
//		c.close();
//	}
//
//}
////update
//	 public void updateData(Student std) throws Exception {
//
//	        Class.forName("com.mysql.cj.jdbc.Driver");
//
//	        Connection c = DriverManager.getConnection(
//	            "jdbc:mysql://localhost:3306/batch1390",
//	            "root",
//	            "root"
//	        );
//
//	        PreparedStatement ps = c.prepareStatement(
//	            "UPDATE student SET name=?, city=? WHERE stud_id=?"
//	        );
//
//	        ps.setString(1, std.getName());
//	        ps.setString(2, std.getCity());
//	        ps.setInt(3, std.getId());
//
//	        int checked = ps.executeUpdate();
//
//	        if (checked > 0) {
//	            System.out.println("Updated successfully!");
//	        } else {
//	            System.out.println("Update failed!");
//	        }
//
//	        ps.close();
//	        c.close();
//	    }
//	}
	public void deleteData(int id) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/batch1390",
            "root",
            "root"
        );

        PreparedStatement ps = c.prepareStatement(
            "DELETE FROM student WHERE stud_id=?"
        );

        ps.setInt(1, id);

        int checked = ps.executeUpdate();

        if (checked > 0) {
            System.out.println("Deleted successfully!");
        } else {
            System.out.println("ID not found!");
        }

        ps.close();
        c.close();
    }
}
