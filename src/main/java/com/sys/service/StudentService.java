package com.sys.service;

import com.sys.entity.Student;

public interface StudentService {
	
	// invoca addStudent del Repository
	public void addStudentCheck(Student student);
	
	// invoca updateStudent del Repository
	public void updateStudentCheck(Student student);
	
	// invoca removeStudent del Repository
	public void removeStudentCheck(int id);
	
	// invoca findAllStudents del Repository
	public void findAllStudentsCheck();
	
	// invoca findAllStudentsByLastName del Repository
	public void findAllStudentsByLastNameCheck(String cog);
	

}
