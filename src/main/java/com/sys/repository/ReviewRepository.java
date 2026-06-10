package com.sys.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sys.entity.Course;
import com.sys.entity.Review;

public interface ReviewRepository extends JpaRepository<Review,Integer>{
	
	
	public List<Review> findByCourse(Course course);

}
