package com.sys.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.sys.entity.Course;
import com.sys.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService{
	
	Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Value("${save.success.message}")
	private String saveSuccessMessage;

	@Value("${save.error.message}")
	private String saveErrorMessage;

	@Value("${delete.success.message}")
	private String deleteSuccessMessage;

	@Value("${delete.error.message}")
	private String deleteErrorMessage;
	
	// Constructor Injection
	private CourseRepository courseRepository;
	
	public CourseServiceImpl(CourseRepository courseRepository) {
		
		this.courseRepository = courseRepository;
	}

	@Override
	public void saveOrUpdateCourseCheck(Course course) {
		
		try {

			courseRepository.save(course);
			log.info(saveSuccessMessage);

		}

		catch (IllegalArgumentException | OptimisticLockingFailureException ex) {

			log.error(saveErrorMessage);

		}
		
		
	}

	@Override
	public void removeCourseCheck(int id) {
		
		try {

			courseRepository.deleteById(id);
			log.info(deleteSuccessMessage);

		} catch (IllegalArgumentException | OptimisticLockingFailureException ex) {

			log.error(deleteErrorMessage);

		}
		
		
	}

}
