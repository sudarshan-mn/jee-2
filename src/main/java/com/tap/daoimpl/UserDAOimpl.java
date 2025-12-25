package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.tap.dao.UserDAO;
import com.tap.model.User;

public class UserDAOimpl implements UserDAO {

	String url="jdbc:mysql://localhost:3306/registr";
	String username ="root";
	String password="78901234";
	private String INSERT_QUERY="INSERT into `user` (username,email,password,phonenumber,addres) "
			+ "values (?,?,?,?,?)";
	
	@Override
	public void addUser(User u) {
		
			
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			PreparedStatement pstmt=con.prepareStatement(INSERT_QUERY);
			 pstmt.setString(1,u.getUsername());
			 pstmt.setString(2,u.getEmail());
			 pstmt.setString(3,u.getPassword());
			 pstmt.setString(4,u.getPhonenumber());
			 pstmt.setString(5,u.getAddres());
			 
			int res= pstmt.executeUpdate();
			
			System.out.println(res);
			 
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
