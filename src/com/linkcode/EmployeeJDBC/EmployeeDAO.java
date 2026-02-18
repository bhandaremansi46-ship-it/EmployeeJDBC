package com.linkcode.EmployeeJDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EmployeeDAO {
  public void addEmployee(EmployeeDTO emp) {
	  try {
		Connection connection=EmployeeDatabaseCon.dbconnection();
		
		String query="INSERT INTO employee (emp_name, id, depno, field, phone_number) VALUES (?, ?, ?, ?, ?)";
		
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setString(1, emp.getEmpName());
		ps.setInt(2,emp.getId());
		ps.setInt(3, emp.getDepno());
		ps.setString(4, emp.getField());
		ps.setString(5, emp.getPhoneNumber());
		
		ps.executeUpdate();
		
		ps.close();
		connection.close();
		System.out.println("Employee Added Successully");
		
		
	  } catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  }
  }
  public void updateEmployee(int id) {

      try {
    	  Scanner sc=new Scanner(System.in);
          Connection connection = EmployeeDatabaseCon.dbconnection();

          while (true) {

              System.out.println("\nEnter your choice for updation");
              System.out.println("1) Employee Name");
              System.out.println("2) Employee Department no");
              System.out.println("3) Employee Field");
              System.out.println("4) Employee Phone Number");
              System.out.println("5) Exit");

              int ch = sc.nextInt();

              switch (ch) {

                  case 1 -> {
                      String query = "UPDATE employee SET emp_name=? WHERE id=?";
                      System.out.println("Enter Name");
                      String name = sc.next();

                      PreparedStatement ps = connection.prepareStatement(query);
                      ps.setString(1, name);
                      ps.setInt(2, id);

                      int rows = ps.executeUpdate();
                      System.out.println(rows > 0
                              ? "Employee name updated successfully"
                              : "Employee not found");

                      ps.close();
                  }

                  case 2 -> {
                      String query = "UPDATE employee SET depno=? WHERE id=?";
                      System.out.println("Enter Dept no");
                      int depno = sc.nextInt();

                      PreparedStatement ps = connection.prepareStatement(query);
                      ps.setInt(1, depno);
                      ps.setInt(2, id);

                      int rows = ps.executeUpdate();
                      System.out.println(rows > 0
                              ? "Employee department updated successfully"
                              : "Employee not found");

                      ps.close();
                  }

                  case 3 -> {
                      String query = "UPDATE employee SET field=? WHERE id=?";
                      System.out.println("Enter Field");
                      String field = sc.next();

                      PreparedStatement ps = connection.prepareStatement(query);
                      ps.setString(1, field);
                      ps.setInt(2, id);

                      int rows = ps.executeUpdate();
                      System.out.println(rows > 0
                              ? "Employee field updated successfully"
                              : "Employee not found");

                      ps.close();
                  }

                  case 4 -> {
                      String query = "UPDATE employee SET phone_number=? WHERE id=?";
                      System.out.println("Enter Phone Number");
                      String phoneNumber = sc.next();

                      PreparedStatement ps = connection.prepareStatement(query);
                      ps.setString(1, phoneNumber);
                      ps.setInt(2, id);

                      int rows = ps.executeUpdate();
                      System.out.println(rows > 0
                              ? "Employee phone number updated successfully"
                              : "Employee not found");

                      ps.close();
                  }

                  case 5 -> {
                      System.out.println("Exit update menu");
                      connection.close();
                      return;   // ✅ DO NOT close Scanner here
                  }

                  default -> System.out.println("Invalid choice, try again");
              }
          }

      } catch (Exception e) {
          e.printStackTrace();
      }
  }

  public void searchEmployee(int id) {
	  try {
		Connection connection=EmployeeDatabaseCon.dbconnection();
		
		String query="SELECT emp_name, id, depno, field, phone_number FROM employee WHERE id=?";
		
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setInt(1, id);
		
		ResultSet set=ps.executeQuery();
		
		if(set.next()) {
			System.out.println(set.getString(1)+"||"+set.getInt(2)+"||"+set.getInt(3)+"||"+set.getString(4)+"||"+set.getString(5));
		}else {
			System.out.println("Employee not found");
		}
		
		connection.close();
		set.close();
		
	  } catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  }
  }
  public void displayEmployee() {
	  try {
		Connection connection=EmployeeDatabaseCon.dbconnection();
		
		String query="SELECT emp_name, id, depno, field, phone_number FROM employee";
		
		PreparedStatement ps=connection.prepareStatement(query);
		ResultSet set=ps.executeQuery();
		
		while(set.next()) {
			System.out.println( set.getString(1)+"||"+set.getInt(2)+"||"+set.getInt(3)+"||"+set.getString(4)+"||"+set.getString(5));
		}
		connection.close();
		ps.close();
		
	  } catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  }
	  
  }
  public void deleteEmployee(int id) {
	    try {
	        Connection connection = EmployeeDatabaseCon.dbconnection();

	        String query = "DELETE FROM employee WHERE id=?";

	        PreparedStatement ps = connection.prepareStatement(query);
	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();   // IMPORTANT LINE

	        if (rows > 0) {
	            System.out.println("Employee deleted successfully");
	        } else {
	            System.out.println("No employee found with id: " + id);
	        }

	        ps.close();
	        connection.close();

	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	}

	
  }
	
	
	


                                                                                                                                                                                                                                                                                  