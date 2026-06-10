package com.sys.service;

import java.util.List;
import java.util.Map;

import com.sys.entity.Company;

public interface CompanyService {
	
	public Company saveOrUpdateCompany(Company company);
	
	public Company findCompanyByVatNumber(String vatNumber);
	
	public List<Company> findAllCompanies();
	
	public List<Company> findByEmployeesNumber(int employeesNumber);
	
	public List<Company> findByEmployeesNumberGreaterThan(int employeesNumber);
	
	public List<Company> findByEmployeesNumberLessThan(int employeesNumber);
	
	public Map<String,Boolean> removeCompany(String vatNumber);
	

}
