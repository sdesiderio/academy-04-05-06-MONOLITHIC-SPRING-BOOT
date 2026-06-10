package com.sys.repository;

import com.sys.entity.Course;

public interface CourseRepository {
	
	public void addCourse(Course course);
	
	public void removeCourse(long id);
	

}
