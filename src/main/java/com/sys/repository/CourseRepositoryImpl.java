package com.sys.repository;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.sys.entity.Course;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Transactional
@Repository
public class CourseRepositoryImpl implements CourseRepository {

	@PersistenceContext
	private EntityManager em;

	@Override
	public void addCourse(Course course) {

		em.persist(course);

	}

	@Override
	public void removeCourse(long id) {

		Course courseToRemove = em.find(Course.class, id);

		em.remove(courseToRemove);

	}

}
