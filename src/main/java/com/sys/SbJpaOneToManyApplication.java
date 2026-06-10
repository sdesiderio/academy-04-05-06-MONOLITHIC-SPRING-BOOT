package com.sys;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sys.entity.Course;
import com.sys.entity.Review;
import com.sys.repository.CourseRepository;
import com.sys.repository.ReviewRepository;

@SpringBootApplication
public class SbJpaOneToManyApplication implements CommandLineRunner{
	
	/*
	 * Constructor injection
	 * 
	 * 1. dichiarazione di variabili di istanza delle componenti 
	 * che si intende iniettare
	 * 
	 * 2. creazione di un costruttore custom in cui si settano
	 * le variabili
	 */
	
	
	private CourseRepository courseRepository;
	private ReviewRepository reviewRepository;
	

	public SbJpaOneToManyApplication(CourseRepository courseRepository, ReviewRepository reviewRepository) {
		
		this.courseRepository = courseRepository;
		this.reviewRepository = reviewRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SbJpaOneToManyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		// begin test insert course con 2 reviews associate
		Course course1 = new Course("Java SE","Basic Course");
		
		
		courseRepository.addCourse(course1);
		
		
		Review review1 = new Review("Rome");
		Review review2 = new Review("Milan");
		
		review1.setCourse(course1);
		review2.setCourse(course1);
		
		reviewRepository.addReview(review1);
		reviewRepository.addReview(review2);
		// end test insert course con 2 reviews associate
		
		
		// begin test delete course e reviews associate
		Course course2 = new Course("Java EE","Advanced Course");
		
		courseRepository.addCourse(course2);
		
		Review review3 = new Review("Florence");
		Review review4 = new Review("Neaples");
		
		review3.setCourse(course2);
		review4.setCourse(course2);
		
		reviewRepository.addReview(review3);
		reviewRepository.addReview(review4);
		
		courseRepository.removeCourse(2);
		// end test delete course e reviews associate
		
		reviewRepository.findAllReviewsByCourse(1).
		forEach((review) -> System.out.println(review.toString()));
		
		
		
	}

}
