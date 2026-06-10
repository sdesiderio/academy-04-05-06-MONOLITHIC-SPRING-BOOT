package com.sys.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.sys.entity.Course;
import com.sys.entity.Review;

import jakarta.persistence.EntityGraph;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class ReviewRepositoryImpl implements ReviewRepository{
	
	@PersistenceContext
	private EntityManager em;

	@Transactional
	@Override
	public void addReview(Review review) {
		
		em.persist(review);
		
	}

	@Override
	public List<Review> findAllReviewsByCourse(long courseId) {
		
		EntityGraph<?> graph = em.getEntityGraph("Course.reviews");

		Map<String, Object> hints = new HashMap<>();
		hints.put("jakarta.persistence.fetchgraph", graph);

		Course course = em.find(Course.class,courseId,hints);
		
		return course.getReviews();
		
		/*
		 * Hibernate eseguirà una query
		 * di JOIN
		 * 
		 * select
        c1_0.id,
        c1_0.description,
        c1_0.title,
        r1_0.course_id,
        r1_0.id,
        r1_0.location 
    from
        course c1_0 
    left join
        review r1_0 
            on c1_0.id=r1_0.course_id 
    where
        c1_0.id=?
		 */
		
		
	}

}
