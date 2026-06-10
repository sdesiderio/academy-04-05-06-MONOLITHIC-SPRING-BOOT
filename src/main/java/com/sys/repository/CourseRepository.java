package com.sys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sys.entity.Course;

public interface CourseRepository extends JpaRepository<Course,Integer>{

}
