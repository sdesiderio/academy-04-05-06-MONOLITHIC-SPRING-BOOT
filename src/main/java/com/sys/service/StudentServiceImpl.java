package com.sys.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.sys.entity.Student;
import com.sys.repository.StudentRepository;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.TransactionRequiredException;

@Service
public class StudentServiceImpl implements StudentService {
	
	
	@Value("${insert.success.message}")
	private String insertSuccessMessage;
	
	@Value("${insert.error.message}")
	private String insertErrorMessage;
	
	@Value("${update.success.message}")
	private String updateSuccessMessage;
	
	@Value("${update.error.message}")
	private String updateErrorMessage;
	
	@Value("${delete.success.message}")
	private String deleteSuccessMessage;
	
	@Value("${delete.error.message}")
	private String deleteErrorMessage;
	
	@Value("${select.all.success.message}")
	private String selectAllSuccessMessage;
	
	@Value("${select.all.by.lastname.success.message}")
	private String selectAllByLastNameSuccessMessage;
	
	@Value("${select.no.data.message}")
	private String selectNoDataMessage;
	
	@Value("${select.error.message}")
	private String selectErrorMessage;
	
	
	

	Logger log = LoggerFactory.getLogger(this.getClass());

	/*
	 * Autowired DI ->>> Spring Core dietro le quinte esegue la seguente azione:
	 * private StudentRepository studentRepository = new StudentRepositoryImpl();
	 */

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public void addStudentCheck(Student student) {

		try {

			studentRepository.addStudent(student);
			log.info(insertSuccessMessage);

		}

		catch (EntityExistsException | IllegalArgumentException | TransactionRequiredException ex) {

			log.error(insertErrorMessage);

		}

	}

	@Override
	public void updateStudentCheck(Student student) {

		try {

			studentRepository.updateStudent(student);
			log.info(updateSuccessMessage);

		}

		catch (IllegalArgumentException | TransactionRequiredException ex) {

			log.error(updateErrorMessage);

		}

	}

	@Override
	public void removeStudentCheck(int id) {

		try {

			studentRepository.removeStudent(id);
			log.info(deleteSuccessMessage);

		}

		catch (IllegalArgumentException | TransactionRequiredException ex) {

			log.error(deleteErrorMessage);

		}

	}

	@Override
	public void findAllStudentsCheck() {

		List<Student> students = new ArrayList<>();

		try {

			students = studentRepository.findAllStudents();

			if (students.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				students.forEach((student) -> log.info(selectAllSuccessMessage + " " + student.toString()));

			}

		}

		catch (IllegalArgumentException ex) {

			log.error(selectErrorMessage);

		}

	}

	@Override
	public void findAllStudentsByLastNameCheck(String cog) {

		List<Student> students = new ArrayList<>();

		try {

			students = studentRepository.findAllStudentsByLastName(cog);

			if (students.isEmpty()) {

				log.info(selectNoDataMessage);
			}

			else {

				students.forEach((student) -> log.info(selectAllByLastNameSuccessMessage + " " + student.toString()));

			}

		}

		catch (IllegalArgumentException ex) {

			log.error(selectNoDataMessage);

		}

	}

}
