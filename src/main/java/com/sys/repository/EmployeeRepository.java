package com.sys.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sys.entity.Employee;


public interface EmployeeRepository extends JpaRepository<Employee,String>{
	
	// save (inserimento + aggiornamento)
	
	// findById (ricerca per PK)
	
	// deleteById (eliminazione per PK)
	
	// findAll() (recupero di tutte le informazioni presenti su una tabella)
	
	/*
	 * NOTA IMPORTANTE!!!!
	 * tutti i metodi di insert + update + delete 
	 * sono @Transactional di default
	 * 
	 */
	
	/*
	 * all'interno di una Interfaccia che estende JPARepository è possibile firmare
	 * uno o più metodi per chiedere a Spring Data JPA di effettuare query che non
	 * sono già fornite di default dal Framework
	 * tali metodi vanno firmati secondo una sintassi decisa dal Framework
	 */
	
	
	/*
	 * find->>> select e from Employee e
	 * By -> where
	 * LastName --->>> e.lastName
	 * lastName --->>> = valore del parametro passato in input
	 */
	 public List<Employee> findByLastName(String lastName);
	 
	 /*
		 * find->>> select e from Employee e
		 * By -> where
		 * Seniority --->>> e.seniority
		 * seniority --->>> = valore del parametro passato in input
		 */
	 public List<Employee> findBySeniority(int seniority);
	 
	 /*
		 * find->>> select e from Employee e
		 * By -> where
		 * Seniority --->>> e.seniority
		 * GreaterThan ---> >
		 * seniority --->>> = valore del parametro passato in input
		 */
	 public List<Employee> findBySeniorityGreaterThan(int seniority);
	 
	 
	 /*
		 * find->>> select e from Employee e
		 * By -> where
		 * Seniority --->>> e.seniority
		 * LessThan ---> >
		 * seniority --->>> = valore del parametro passato in input
		 */
	 public List<Employee> findBySeniorityLessThan(int seniority);
	 
	 
	 /*
	  * esempio dell'uso di JPQL in un'applicazione Spring Data JPA
	  * 
	  * se usiamo l'annotation @Query sopra la firma di un metodo
	  * e inseriamo una query JPQL il Framework non esige che il
	  * metodo sia firmato con una specifica sintassi
	  * 
	  */
	 
	 @Query("select e from Employee e where e.firstName=:nome")
	 public List<Employee> searchByFirstName(@Param("nome") String nome);
	 
	 
	 /*
	  * esempio dell'uso di SQL nativo in un'applicazione Spring Data JPA
	  * 
	  * se vogliamo fa reseguire al Framework una query sql nell'annotation @Query
	  * dobbiamo scrivere il codice nativo sql nel'attributo value ed esplicitare
	  * nativeQuery=true
	  */
	 @Query(value="select * from employee where first_name=:nome and last_name=:cognome",nativeQuery=true)
	 public List<Employee> searchByFirstNameAndLastName(@Param("nome") String nome, @Param ("cognome") String cognome);
	 
	 
	 
	 
	 
	 
	 
	 
	

}
