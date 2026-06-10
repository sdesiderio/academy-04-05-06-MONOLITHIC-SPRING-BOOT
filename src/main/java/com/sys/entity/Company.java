package com.sys.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Company implements Serializable{
	
	@Id
	@Column(name="vat_number",length=11)
	private String vatNumber;
	
	@Column(name="business_name")
	public String businessName;
	
	@Column(name="legal_address")
	private String legalAddress;
	
	@Column(name="employees_number")
	private int employeesNumber;

	public String getVatNumber() {
		return vatNumber;
	}

	public void setVatNumber(String vatNumber) {
		this.vatNumber = vatNumber;
	}

	public String getBusinessName() {
		return businessName;
	}

	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}

	public String getLegalAddress() {
		return legalAddress;
	}

	public void setLegalAddress(String legalAddress) {
		this.legalAddress = legalAddress;
	}

	public int getEmployeesNumber() {
		return employeesNumber;
	}

	public void setEmployeesNumber(int employeesNumber) {
		this.employeesNumber = employeesNumber;
	}
	
	protected Company() {
		
	}

	public Company(String vatNumber, String businessName, String legalAddress, int employeesNumber) {
		
		this.vatNumber = vatNumber;
		this.businessName = businessName;
		this.legalAddress = legalAddress;
		this.employeesNumber = employeesNumber;
	}
	
	
	

}
