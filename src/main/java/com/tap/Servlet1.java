package com.tap;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import com.tap.models.User;
import com.tap.daoImpl.DaoImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Servlet1 extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	String name=req.getParameter("Name");
        String phone=req.getParameter("Phonenumber");
        String email=req.getParameter("Email");
        String address=req.getParameter("Address");
        String  password=req.getParameter("Password");
        
        
        
        
       User u=new User(name, phone, email,address, password);
       DaoImpl di=new DaoImpl();
       di.addUser(u);
        
      PrintWriter out=resp.getWriter();
      out.println("your Data is collected "+name+" "+phone+" "+email+" "+address+" "+password+" ");
    }
}
