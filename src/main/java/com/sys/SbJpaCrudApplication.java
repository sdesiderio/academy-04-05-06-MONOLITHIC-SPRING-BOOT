package com.sys;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sys.entity.Student;
import com.sys.service.StudentService;

@SpringBootApplication
public class SbJpaCrudApplication implements CommandLineRunner{

	
	/*
	 * Autowired injection
	 * dietro le quinte l'ApplicationContect di Spring 
	 * eseguirà la seguente azione:
	 * 
	 * private StudentService studentService = new StudentServiceImpl();
	 */
	@Autowired
	private StudentService studentService;
	
	
	
	public static void main(String[] args) {
		SpringApplication.run(SbJpaCrudApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		// begin test insert
		Student student1 = new Student("Mario","Rossi",23); // id 1
		Student student2 = new Student("Giulio","Verdi",25); // id 2
		Student student3 = new Student("Giada","Lorenzi",26); // id 3
		Student student4 = new Student("Giovanna","Sesti",28); // id 4
		
		studentService.addStudentCheck(student1);
		studentService.addStudentCheck(student2);
		studentService.addStudentCheck(student3);
		studentService.addStudentCheck(student4);
		// end test insert
		
		
		// begin test update
		Student studentToUpdate = new Student(3,"Giada","Lorenzi",27);
		
		studentService.updateStudentCheck(studentToUpdate);
		// end test update
		
		// begin test delete
		studentService.removeStudentCheck(1);
		// end test delete
		
		// begin test select all students
		studentService.findAllStudentsCheck();
		// end test select all students
		
		// begin test select all students by lastName
		studentService.findAllStudentsByLastNameCheck("Verdi");
		// end test select all students by lastName
		
		
	}

}
