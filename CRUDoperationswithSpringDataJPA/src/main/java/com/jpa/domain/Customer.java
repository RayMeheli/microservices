/**
 *
 */
package com.jpa.domain;

import com.jpa.dto.CustomerDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 *
 */
@Entity
public class Customer {
	@Id
	@Column(name = "phone_no")
	private Long phoneNumber;
	private String name;
	private Integer age;
	private Character gender;
	private String address;
	@Column(name = "plan_Id")
	private Integer planId;

	/**
	 *
	 */
	public Customer() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param phoneNumber
	 * @param name
	 * @param age
	 * @param gender
	 * @param address
	 * @param planId
	 */
	public Customer(Long phoneNumber, String name, Integer age, Character gender, String address, Integer planId) {
		this.phoneNumber = phoneNumber;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.address = address;
		this.planId = planId;
	}

	public Long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public Character getGender() {
		return gender;
	}

	public void setGender(Character gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getPlanId() {
		return planId;
	}

	public void setPlanId(Integer planId) {
		this.planId = planId;
	}

	@Override
	public String toString() {
		return "Customer [phoneNumber=" + phoneNumber + ", name=" + name + ", age=" + age + ", gender=" + gender
				+ ", address=" + address + ", planId=" + planId + "]";
	}

	public static CustomerDTO prepareCustomerDTO(Customer customer) {
		CustomerDTO customerDT = new CustomerDTO();
		customerDT.setPhoneNumber(customer.getPhoneNumber());
		customerDT.setName(customer.getName());
		customerDT.setAge(customer.getAge());
		customerDT.setGender(customer.getGender());
		customerDT.setAddress(customer.getAddress());
		customerDT.setPlanId(customer.getPlanId());
		return customerDT;
	}

}
