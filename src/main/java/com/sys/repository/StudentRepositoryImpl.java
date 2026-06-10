package com.sys.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.sys.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class StudentRepositoryImpl implements StudentRepository{
	
	/*
	 * per inizializzare l'EntityManager (Interfaccia JPA)
	 * occorre usare l'annotation @PersistenceContext
	 * e dichiarare una variabile di tipo EntityManager
	 */
	@PersistenceContext
	private EntityManager em;

	@Transactional
	@Override
	public void addStudent(Student student) {
		
		/* 1. Hibernate cerca l'annotation @Transcational in quanto per eseguire 
		 * l'operazione sul database necessita dell'apertura di un contesto 
		 * transazionale
		 * 
		 * 2. Hibernate traduce la riga di codice em.persistence(student)
		 * nel seguente script sql : insert into STUDENT (first_name,last_name,age)
		 * values (contenuto dell'oggetto passato in input) 
		 * 
		 * 
		 */
		em.persist(student);
		
		// 3. dopo avere eseguito l'inserimento sul database chiude la transazione
		
	}

	@Transactional
	@Override
	public void updateStudent(Student student) {
		
		em.merge(student);
		
		
		
	}

	@Transactional
	@Override
	public void removeStudent(int id) {
		
		// select * from student where id= id passato in input
		Student studentToRemove = em.find(Student.class,id);
		
		// delete from student where id = id passato in input
		em.remove(studentToRemove);
		
	}

	@Override
	public List<Student> findAllStudents() {
		
		/*
		 * ad Hibernate arriva in input la query JPQL select s from Student s
		 * Hibernate traduce la query JPQL nella seguente query sql:
		 * select * from student
		 */
		return em.createNamedQuery("Student.findAllStudents",Student.class).
				getResultList();
		
		
	}

	@Override
	public List<Student> findAllStudentsByLastName(String cog) {
		
		/*Hibernate traduce la query JPQL nella seguente query sql:
			 * select * from student where last_name=cog */
		return em.createNamedQuery("Student.findAllStudentsByLastName",Student.class).
				setParameter("cognome",cog).getResultList();
		
		
	}

}
