package com.Bean;

public class Employee {
	private String empName;
	private String empId;
	private String address;

	/**
	 *
	 */
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	/**
	 * @param empName
	 * @param empId
	 * @param address
	 */
	public Employee(String empName, String empId, String address) {
		this.empName = empName;
		this.empId = empId;
		this.address = address;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "employee [empName=" + empName + ", empId=" + empId + ", address=" + address + "]";
	}


}
