package com.sys.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sys.entity.Company;


public interface CompanyRepository extends JpaRepository<Company,String>{
	
	
	// recupero di tutte le companies con un numero di dipendenti = determinata soglia
	public List<Company> findByEmployeesNumber(int employeesNumber);
	
	// recupero di tutte le companies con un numero di dipendenti > determinata soglia
	public List<Company> findByEmployeesNumberGreaterThan(int employeesNumber);
	
	// recupero di tutte le companies con un numero di dipendenti < determinata soglia
	public List<Company> findByEmployeesNumberLessThan(int employeesNumber);
	
	

}
