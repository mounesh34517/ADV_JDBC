package com.ait.jdbc;

import java.sql.*;
import java.util.Scanner;

public class EmployeeDatabase {

	public static void main(String[] args) {
		
		String url="jdbc:mysql://localhost:3306/emp_system";
		String user="root";
		String pwd="root";
		
		Scanner sc=new Scanner(System.in);
		try {
			Connection conn=DriverManager.getConnection(url,user,pwd);
			
			while(true) {
				System.out.println("====Employee Management System====");
				System.out.println("1. Add Employee");
				System.out.println("2. View Employees");
				System.out.println("3. Update Employee");
				System.out.println("4. Delete Employee");
				System.out.println("5. Exit");
				
				System.out.println("Choose your option:");
				int option=sc.nextInt();
				
				switch(option) {
				case 1:
					addEmployee(conn,sc);
					break;
				case 2:
					viewEmployees(conn);
					break;
				case 3:
					updateEmployee(conn,sc);
					break;
				case 4:
					deleteEmployee(conn,sc);
					break;
				case 5:
					System.out.println("Thank you..");
					conn.close();
					sc.close();
					System.exit(0);
					
				default:
					System.out.println("Choose correct option from menu...");
				}
			}
		}
		catch(SQLException s) {
			s.printStackTrace();
		}
		

	}
	
	public static void addEmployee(Connection conn,Scanner sc) throws SQLException {
		
		System.out.println("Enter the Employee Id:");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Employee Name:");
		String name=sc.nextLine();
		System.out.println("Enter the Employee Address:");
		String address=sc.nextLine();
		System.out.println("Enter the Employee Salary:");
		Double salary=sc.nextDouble();
		
		String sql="insert into employee(eid,ename,address,salary) values(?,?,?,?);";
		
		PreparedStatement pst=conn.prepareStatement(sql);
		
		pst.setInt(1, id);
		pst.setString(2, name);
		pst.setString(3, address);
		pst.setDouble(4, salary);
		
		int row=pst.executeUpdate();
		if(row>0) {
			System.out.println("Employee Added Successfully.");
		}
		else {
			System.out.println("Employee Not Added..");
		}
		
		
		
	}
	
	public static void viewEmployees(Connection conn) throws SQLException {
		
		String sql="select * from employee;";
		
		PreparedStatement pst=conn.prepareStatement(sql);
		
		ResultSet rs=pst.executeQuery();
		
		System.out.println("Emp ID"+"\t"+" Emp Name"+"\t"+"Emp Address"+"\t"+"Emp Salary");
		
		while(rs.next()) {
			System.out.println(rs.getInt("eid")+"\t"+rs.getString("ename")+"\t"+rs.getString("address")+"\t"+rs.getDouble("salary"));
		}	
	}
	public static void updateEmployee(Connection conn, Scanner sc) {
		
	}
	
	public static void deleteEmployee(Connection conn, Scanner sc) throws SQLException {
		
		System.out.println("Enter the Employee Id to delete:");
		int id=sc.nextInt();
			
		String sql="delete from employee where eid=?";
		
		PreparedStatement pst=conn.prepareStatement(sql);
		
		pst.setInt(1, id);
		
		
		int row=pst.executeUpdate();
		if(row>0) {
			System.out.println("Employee Deleted Successfully.");
		}
	}
}



















