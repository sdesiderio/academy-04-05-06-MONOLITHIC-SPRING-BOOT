package com.sys.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Size;

public class CompanyDTO implements Serializable{
	
	@Size(min=11,max=11)
	private String vatNumber;
	
	
	private String businessName;
	private String legalAddress;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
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
	
	protected CompanyDTO() {
		
	}
	
	public CompanyDTO(String vatNumber, String businessName, String legalAddress, int employeesNumber) {
		
		this.vatNumber = vatNumber;
		this.businessName = businessName;
		this.legalAddress = legalAddress;
		this.employeesNumber = employeesNumber;
	}
	
	
	

}
