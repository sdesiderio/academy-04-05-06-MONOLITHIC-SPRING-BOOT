package com.sys.service;


import com.sys.entity.Employee;
import com.sys.exception.EntityNotExistsException;

public interface EmployeeService {
	
	public void saveOrUpdateEmployeeCheck(Employee employee);
	
	public void removeEmployeeCheck(String passportNumber);
	
	public void findAllEmployeesCheck();
	
	public void findAllEmployeesByLastNameCheck(String lastName);
	
	public void findAllEmployeesBySeniorityCheck(int seniority);
	
	public void findAllEmployeesBySeniorityGreaterThanCheck(int seniority);
	
	public void findAllEmployeesBySeniorityLessThanCheck(int seniority);
	
	public Employee findByPassportNumberCheck(String passportNumber) throws EntityNotExistsException;
	
	public void searchByFirstNameCheck(String firstName);
	
	public void searchByFirstNameAndLastNameCheck(String firstName,String lastName);
}
