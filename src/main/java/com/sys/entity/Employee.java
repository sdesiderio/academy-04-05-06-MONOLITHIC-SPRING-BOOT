package com.sys.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee implements Serializable{
	
	@Id
	@Column(name="passport_number",length=5)
	private String passportNumber;
	
	@Column(name="first_name")
	private String firstName;
	
	@Column(name="last_name")
	private String lastName;
	
	private int seniority;

	public String getPassportNumber() {
		return passportNumber;
	}

	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getSeniority() {
		return seniority;
	}

	public void setSeniority(int seniority) {
		this.seniority = seniority;
	}
	
	protected Employee() {
		
	}

	public Employee(String passportNumber, String firstName, String lastName, int seniority) {
		
		this.passportNumber = passportNumber;
		this.firstName = firstName;
		this.lastName = lastName;
		this.seniority = seniority;
	}

	@Override
	public String toString() {
		return "Employee [passportNumber=" + passportNumber + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", seniority=" + seniority + "]";
	}
	

}
