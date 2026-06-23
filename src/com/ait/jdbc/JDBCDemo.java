package com.ait.jdbc;

import java.sql.*;
import java.util.Scanner;

public class JDBCDemo {

	public static void main(String[] args) throws SQLException {
		
		String url="jdbc:mysql://localhost:3306/db_developer";
		String username="root";
		String pswd="root";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn=DriverManager.getConnection(url,username,pswd);
			
			String sql="insert into employee values(?,?,?);";
			
			PreparedStatement pst=conn.prepareStatement(sql);
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Employee Id:");
			int id=sc.nextInt();
			sc.nextLine();
			
			pst.setInt(1, id);
			System.out.println("Enter Employee Name:");
			String name=sc.next();
			pst.setString(2, name);
			System.out.println("Enter Employee Address:");
			String address=sc.next();
			pst.setString(3, address);
			
			int rows=pst.executeUpdate();
			
			
//			while(data.next()) {
//				System.out.println("Emp Id:"+data.getInt("eid")+" Emp Name:"+data.getString("ename")+" Emp Address:"+data.getString("address"));
//			}
			System.out.println(rows+" row/rows inserted...");
			sc.close();
			conn.close();
			
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		finally{
			
		}

	}

}










