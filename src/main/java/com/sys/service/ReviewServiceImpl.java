package com.sys.service;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.TransactionException;
import org.hibernate.exception.SQLGrammarException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.CannotCreateTransactionException;

import com.sys.entity.Course;
import com.sys.entity.Review;
import com.sys.repository.CourseRepository;
import com.sys.repository.ReviewRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.QueryTimeoutException;

@Service
public class ReviewServiceImpl implements ReviewService{
	
    Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Value("${save.success.message}")
	private String saveSuccessMessage;

	@Value("${save.error.message}")
	private String saveErrorMessage;
	
	@Value("${select.success.message}")
	private String selectSuccessMessage;

	@Value("${select.no.data.message}")
	private String selectNoDataMessage;

	@Value("${select.error.message}")
	private String selectErrorMessage;
	
	
	// Constructor Injection
	private CourseRepository courseRepository;
	private ReviewRepository reviewRepository;

	public ReviewServiceImpl(CourseRepository courseRepository, ReviewRepository reviewRepository) {
		
		this.courseRepository = courseRepository;
		this.reviewRepository = reviewRepository;
	}

	@Override
	public void saveOrUpdateReviewCheck(Review review) {
		
		try {

			reviewRepository.save(review);
			log.info(saveSuccessMessage);

		}

		catch (IllegalArgumentException | OptimisticLockingFailureException ex) {

			log.error(saveErrorMessage);

		}
		
	}

	@Override
	public void findReviewsByCourseCheck(int courseId) {
		
		
		List<Review> reviews = new ArrayList<>();
		
		Course course = courseRepository.findById(courseId).
				orElseThrow(()-> new EntityNotFoundException());
		
		
		try {
		
		reviews = reviewRepository.findByCourse(course);
		
		if (reviews.isEmpty()) {
			
			log.info(selectNoDataMessage);
		}
		
		else {
			
			reviews.forEach((review)-> log.info(selectSuccessMessage + " " + review.toString()));
			
		}
		
		}
		
		catch (DataAccessException | QueryTimeoutException | TransactionException | SQLGrammarException
				| CannotCreateTransactionException ex) {

			log.error(selectErrorMessage);

		}
		
	}

}
