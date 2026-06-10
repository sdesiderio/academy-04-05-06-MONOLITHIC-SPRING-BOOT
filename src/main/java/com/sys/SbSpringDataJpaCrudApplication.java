package com.sys;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sys.entity.Employee;
import com.sys.service.EmployeeService;

@SpringBootApplication
public class SbSpringDataJpaCrudApplication implements CommandLineRunner{
	
	// Constructor Injection
	private EmployeeService employeeService;
	
	public SbSpringDataJpaCrudApplication(EmployeeService employeeService) {
		
		this.employeeService = employeeService;
	}

	public static void main(String[] args) {
		SpringApplication.run(SbSpringDataJpaCrudApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		// begin test insert
		Employee employee1 = new Employee("1028I","Mario","Rossi",3);
		Employee employee2 = new Employee("1028L","Giulio","Verdi",7);
		Employee employee3 = new Employee("1028M","Maria","Proto",2);
		Employee employee4 = new Employee("1028N","Giuseppe","Sestito",4);
		
		employeeService.saveOrUpdateEmployeeCheck(employee1);
		employeeService.saveOrUpdateEmployeeCheck(employee2);
		employeeService.saveOrUpdateEmployeeCheck(employee3);
		employeeService.saveOrUpdateEmployeeCheck(employee4);
		// end test insert
		
		// begin test update
		Employee employeeToUpdate = new Employee("1028C","Maria","Proto",10);
		
		employeeService.saveOrUpdateEmployeeCheck(employeeToUpdate);
		// end test update
		
		// begin test delete
		employeeService.removeEmployeeCheck("1028L");
		// end test delete
		
		// begin test select all
		employeeService.findAllEmployeesCheck();
		// end test select all
		
		
		// begin test select all by lastName
		employeeService.findAllEmployeesByLastNameCheck("Rossi");
		// end test select all by lastName
		
		// begin test select all by seniority
		employeeService.findAllEmployeesBySeniorityCheck(3);
		// end test select all by seniority
		
		// begin test select all by seniority greater than
		employeeService.findAllEmployeesBySeniorityGreaterThanCheck(2);
		// end test select all by seniority greater than
		
		// begin test select all by seniority less than
	    employeeService.findAllEmployeesBySeniorityLessThanCheck(4);
		// end test select all by seniority less than
	    
	    
	    // begin test select all by firstname
	    employeeService.searchByFirstNameCheck("Giuseppe");
	    // end test select all by firstname
	    
	    // begin test select all by firstname and lastname
	    employeeService.searchByFirstNameAndLastNameCheck("Maria", "Proto");;
	    // end test select all by firstname and lastname
	    
	    // begin test select per passport number
	    employeeService.findByPassportNumberCheck("1028N");
	    // end test selecy per passport number
	    
	    // to do---->>>> stampare contenuto oggetto tramite toString
	    
	
	}

}
