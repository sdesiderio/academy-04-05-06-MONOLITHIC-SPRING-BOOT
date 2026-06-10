package com.sys.repository;

import java.util.List;

import com.sys.entity.Student;

public interface StudentRepository {
	
	public void addStudent(Student student);
	
	public void updateStudent(Student student);
	
	public void removeStudent(int id);
	
	public List<Student> findAllStudents();
	
	public List<Student> findAllStudentsByLastName(String lastName);
	
	

}
