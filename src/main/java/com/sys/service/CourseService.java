package com.sys.service;

import com.sys.entity.Course;

public interface CourseService {
	
	public void saveOrUpdateCourseCheck(Course course);
	
	public void removeCourseCheck(int id);
	

}
