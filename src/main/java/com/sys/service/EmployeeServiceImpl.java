package com.sys.service;

import java.util.ArrayList;
import java.util.List;

import com.sys.entity.Employee;
import com.sys.repository.EmployeeRepository;

import org.hibernate.TransactionException;
import org.hibernate.exception.SQLGrammarException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.CannotCreateTransactionException;

import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.QueryTimeoutException;

import com.sys.exception.EntityNotExistsException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	Logger log = LoggerFactory.getLogger(this.getClass());

	@Value("${save.success.message}")
	private String saveSuccessMessage;

	@Value("${save.error.message}")
	private String saveErrorMessage;

	@Value("${delete.success.message}")
	private String deleteSuccessMessage;

	@Value("${delete.error.message}")
	private String deleteErrorMessage;

	@Value("${select.success.message}")
	private String selectSuccessMessage;

	@Value("${select.no.data.message}")
	private String selectNoDataMessage;

	@Value("${select.error.message}")
	private String selectErroMessage;

	@Value("${select.by.lastname.success}")
	private String selectByLastNameSuccess;

	@Value("${select.by.seniority.success}")
	private String selectBySenioritySuccess;

	@Value("${select.by.seniority.greater.than.success}")
	private String selectBySeniorityGreaterThanSuccess;

	@Value("${select.by.seniority.less.than.success}")
	private String selectBySeniorityLessThanSuccess;
	
	@Value("${select.by.firstname.success}")
	private String selectByFirstNameSuccess;
	
	@Value("${select.by.firstname.and.lastname.success}")
	private String selectByFirstNameAndLastNameSuccess;
	

	// Constructor Injection
	private EmployeeRepository employeeRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {

		this.employeeRepository = employeeRepository;
	}

	@Override
	public void saveOrUpdateEmployeeCheck(Employee employee) {

		try {

			/*
			 * @PersistenceContext
			 * private EntityManager;
			 * em.persist(employee);
			 * Hibernate traduce il persist in un insert sql
			 */
			employeeRepository.save(employee);
			log.info(saveSuccessMessage);

		}

		catch (IllegalArgumentException | OptimisticLockingFailureException ex) {

			log.error(saveErrorMessage);

		}

	}

	@Override
	public void removeEmployeeCheck(String passportNumber) {

		try {

			employeeRepository.deleteById(passportNumber);
			log.info(deleteSuccessMessage);

		} catch (IllegalArgumentException | OptimisticLockingFailureException ex) {

			log.error(deleteErrorMessage);

		}

	}

	@Override
	public void findAllEmployeesCheck() {

		List<Employee> employees = new ArrayList<>();

		try {

			employees = employeeRepository.findAll();

			if (employees.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				employees.forEach((employee) -> log.info(selectSuccessMessage + " " + employee.toString()));

			}

		}

		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErroMessage);

		}

	}

	@Override
	public void findAllEmployeesByLastNameCheck(String lastName) {

		List<Employee> employees = new ArrayList<>();

		try {

			employees = employeeRepository.findByLastName(lastName);

			if (employees.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				employees.forEach((employee) -> log.info(selectByLastNameSuccess + " " + employee.toString()));

			}

		}

		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErroMessage);

		}

	}

	@Override
	public void findAllEmployeesBySeniorityCheck(int seniority) {

		List<Employee> employees = new ArrayList<>();

		try {

			employees = employeeRepository.findBySeniority(seniority);

			if (employees.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				employees.forEach((employee) -> log.info(selectBySenioritySuccess + " " + employee.toString()));

			}

		}

		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErroMessage);

		}

	}

	@Override
	public void findAllEmployeesBySeniorityGreaterThanCheck(int seniority) {

		List<Employee> employees = new ArrayList<>();

		try {

			employees = employeeRepository.findBySeniorityGreaterThan(seniority);

			if (employees.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				employees.forEach(
						(employee) -> log.info(selectBySeniorityGreaterThanSuccess + " " + employee.toString()));

			}

		}

		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErroMessage);

		}

	}

	@Override
	public void findAllEmployeesBySeniorityLessThanCheck(int seniority) {

		List<Employee> employees = new ArrayList<>();

		try {

			employees = employeeRepository.findBySeniorityLessThan(seniority);

			if (employees.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				employees.forEach((employee) -> log.info(selectBySeniorityLessThanSuccess + " " + employee.toString()));

			}

		}

		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErroMessage);

		}

	}

	@Override
	public Employee findByPassportNumberCheck(String passportNumber) throws EntityNotExistsException {
		
		return employeeRepository.findById(passportNumber).
				orElseThrow(()-> 
				new EntityNotExistsException
				("passport number " + passportNumber + " " + "not found"));
		
		
	}

	@Override
	public void searchByFirstNameCheck(String firstName) {
		
		List<Employee> employees = new ArrayList<>();

		try {

			employees = employeeRepository.searchByFirstName(firstName);

			if (employees.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				employees.forEach((employee) -> log.info(selectByFirstNameSuccess + " " + employee.toString()));

			}

		}

		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErroMessage);

		}
		
	}

	@Override
	public void searchByFirstNameAndLastNameCheck(String firstName, String lastName) {
		

		List<Employee> employees = new ArrayList<>();

		try {

			employees = employeeRepository.searchByFirstNameAndLastName(firstName,lastName);

			if (employees.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				employees.forEach((employee) -> log.info(selectByFirstNameAndLastNameSuccess + " " + employee.toString()));

			}

		}

		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErroMessage);

		}
		
		
		
		
	}

}
