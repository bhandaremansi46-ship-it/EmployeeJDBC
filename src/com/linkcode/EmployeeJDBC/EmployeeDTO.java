package com.linkcode.EmployeeJDBC;

public class EmployeeDTO {
	private String EmpName;
	private int id;
	private int depno;
	private String field;
	private String phoneNumber;
	public EmployeeDTO(String empName, int id, int depno, String field, String phoneNumber) {
		super();
		EmpName = empName;
		this.id = id;
		this.depno = depno;
		this.field = field;
		this.phoneNumber = phoneNumber;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getDepno() {
		return depno;
	}
	public void setDepno(int depno) {
		this.depno = depno;
	}
	public String getField() {
		return field;
	}
	public void setField(String field) {
		this.field = field;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	

}
