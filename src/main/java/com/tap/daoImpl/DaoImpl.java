package com.tap.daoImpl;
import com.tap.dao.Dao;
import com.tap.models.User;
import java.util.*;
import java.sql.*;

public class DaoImpl implements Dao{
     static final String  QUERY="Insert into registereddetails (name,password,email,phone_number,address) values (?,?,?,?,?)";
     private static final String URL="jdbc:mysql://localhost:3306/registerPage";
 	private static final String USERNAME="root";
 	private static final String PASSWORD="ramana23";
	@Override
	public void  addUser(User u) {
	      
      try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(URL,USERNAME,PASSWORD);
		
		PreparedStatement pstmt=con.prepareStatement(QUERY);
		
		
		pstmt.setString(1, u.getName());
		pstmt.setString(2, u.getPassword());
		pstmt.setString(3, u.getEmail());
		pstmt.setString(4, u.getPhone());
		pstmt.setString(5, u.getAddress());
		
		int res=pstmt.executeUpdate();
		
		System.out.println(res);
		
	} catch (ClassNotFoundException e) {

		e.printStackTrace();
	} catch (SQLException e) {
		e.printStackTrace();
	}
    
 }

}

