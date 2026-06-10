package com.sys;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sys.entity.Course;
import com.sys.entity.Review;
import com.sys.service.CourseService;
import com.sys.service.ReviewService;

@SpringBootApplication
public class SbSpringDataJpaOneToManyApplication implements CommandLineRunner{
	
	private CourseService courseService;
	private ReviewService reviewService;
	
	
	public SbSpringDataJpaOneToManyApplication(CourseService courseService, ReviewService reviewService) {
	
		this.courseService = courseService;
		this.reviewService = reviewService;
	}

	public static void main(String[] args) {
		SpringApplication.run(SbSpringDataJpaOneToManyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		// begin test inserimento di un course e associazione di due reviews
		Course course1 = new Course("Langchain");
		
		courseService.saveOrUpdateCourseCheck(course1);
		
		
		Review review1 = new Review("Rome");
		Review review2 = new Review("Turin");
		
		review1.setCourse(course1);
		review2.setCourse(course1);
		
		reviewService.saveOrUpdateReviewCheck(review1);
		reviewService.saveOrUpdateReviewCheck(review2);
		// end test inserimento di un course e associazione di due review
		
		
		// begin test eliminazione di un course e delle sue reviews associate
		Course course2 = new Course("C#");
		
		courseService.saveOrUpdateCourseCheck(course2);
		
		Review review3 = new Review("London");
		Review review4 = new Review("Paris");
		
		review3.setCourse(course2);
		review4.setCourse(course2);
		
		reviewService.saveOrUpdateReviewCheck(review3);
		reviewService.saveOrUpdateReviewCheck(review4);
		
		courseService.removeCourseCheck(6);
		// end test eliminazione di un course e delle sue reviews associate
		
		// begin test join (ricerca di tutte le reviews associate ad un course)
		reviewService.findReviewsByCourseCheck(1);
		// end test join (ricerca di tutte le reviews associate ad un course)

	}

}
