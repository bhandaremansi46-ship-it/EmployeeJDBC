package com.linkcode.EmployeeJDBC;

import java.util.Scanner;

public class EmployeeMain {
	public static void main(String[] args) {
		EmployeeDAO dao=new EmployeeDAO();
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("Employee Management");
			System.out.println("1)insert");
			System.out.println("2)Update");
			System.out.println("3)Search");
			System.out.println("4)Display");
			System.out.println("5)Delete");
			System.out.println("6)Exit");
			System.out.println("Enter Your choice");
			int ch=sc.nextInt();
			switch(ch) {
			case 1->{
				System.out.println("Enter a Employee Name");
				String name=sc.next();
				System.out.println("Enter Employee id");
				int id=sc.nextInt();
				System.out.println("Enter a Department no");
				int deptno =sc.nextInt();
				System.out.println("Enter a field ");
				String field=sc.next();
				System.out.println("Enter Employee phone number");
				String phoneNumber=sc.next();
				dao.addEmployee(new EmployeeDTO(name, id , deptno , field, phoneNumber));
			}
			case 2->{
				System.out.println("Enter Employee id");
				int id=sc.nextInt();
				dao.updateEmployee(id);
			}
			case 3->{
				System.out.println("Enter Employee id");
				int id=sc.nextInt();
				dao.searchEmployee(id);
			}
			case 4->{
				System.out.println("Display Employee Details   ");
				dao.displayEmployee();
			}
			case 5->{
				System.out.println("Enter a id to delete Employee Details");
				int id=sc.nextInt();
				dao.deleteEmployee(id);
			}
			case 6->{
				System.out.println("Exit");
				return;
			}
			
			default->System.out.println("inavlid choice");
			}
		}
		
	} 

}
