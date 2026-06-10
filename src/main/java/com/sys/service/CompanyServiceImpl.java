package com.sys.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.TransactionException;
import org.hibernate.exception.SQLGrammarException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.CannotCreateTransactionException;

import com.sys.entity.Company;
import com.sys.repository.CompanyRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.QueryTimeoutException;

@Service
public class CompanyServiceImpl implements CompanyService{
	
	private CompanyRepository companyRepository;
	
	public CompanyServiceImpl(CompanyRepository companyRepository) {
	
		this.companyRepository = companyRepository;
	}

	@Override
	public Company saveOrUpdateCompany(Company company) {
		
		Company savedCompany = null;
		
		try {
		
		savedCompany = companyRepository.save(company);
		
		}
		
		catch(IllegalArgumentException | OptimisticLockingFailureException ex) {
		
			ex.printStackTrace();
			
		}
		
		return savedCompany;
		
		
		
	}

	@Override
	public Company findCompanyByVatNumber(String vatNumber) {
		
		return companyRepository.findById(vatNumber).
			orElseThrow(()-> new EntityNotFoundException());
		
	}

	@Override
	public List<Company> findAllCompanies() {
		
		
		List<Company> companies = new ArrayList<>();
		
		try {
		
		companies = companyRepository.findAll();
		
		}
		
		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {
			
			ex.printStackTrace();
		}
		
		return companies;
		
		
	}

	@Override
	public List<Company> findByEmployeesNumber(int employeesNumber) {
		
     List<Company> companies = new ArrayList<>();
		
		try {
		
		companies = companyRepository.findByEmployeesNumber(employeesNumber);
		
		}
		
		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {
			
			ex.printStackTrace();
		}
		
		return companies;
		
		
	}

	@Override
	public List<Company> findByEmployeesNumberGreaterThan(int employeesNumber) {
		
       List<Company> companies = new ArrayList<>();
		
		try {
		
		companies = companyRepository.findByEmployeesNumberGreaterThan(employeesNumber);
		
		}
		
		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {
			
			ex.printStackTrace();
		}
		
		return companies;
		
		
		
	}

	@Override
	public List<Company> findByEmployeesNumberLessThan(int employeesNumber) {
		
     List<Company> companies = new ArrayList<>();
		
		try {
		
		companies = companyRepository.findByEmployeesNumberLessThan(employeesNumber);
		
		}
		
		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {
			
			ex.printStackTrace();
		}
		
		return companies;
	}

	@Override
	public Map<String, Boolean> removeCompany(String vatNumber) {
		
		Map<String,Boolean> deletionMap = new HashMap<>();
		
		try {
		
		if (companyRepository.existsById(vatNumber)) {
			
			try {
			
			companyRepository.deleteById(vatNumber);
			deletionMap.put("deletion",true);
			
			}
			
			catch(IllegalArgumentException | OptimisticLockingFailureException ex) {
				
				deletionMap.put("deletion", false);
				ex.printStackTrace();
				
			}
			
		}
		
		else {
			
			deletionMap.put("deletion", false);
		}
		}
		
		catch(IllegalArgumentException ex) {
			
			deletionMap.put("deletion", false);
			ex.printStackTrace();
		}
		
		
		return deletionMap;
	}

}
