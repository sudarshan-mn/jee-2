package com.tap;

import java.io.IOException;

import com.tap.dao.UserDAO;
import com.tap.daoimpl.UserDAOimpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class registerServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	String username=req.getParameter("username");
	String email=req.getParameter("email");
	String password=req.getParameter("password");
	String phonenumber=req.getParameter("phonenumber");
	String addres=req.getParameter("addres");
	
	User u =new User(username, email, password, phonenumber, addres);
	UserDAO impl=new UserDAOimpl();
	impl.addUser(u);
	
	}

}
