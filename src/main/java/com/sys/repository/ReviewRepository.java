package com.sys.repository;

import java.util.List;

import com.sys.entity.Review;

public interface ReviewRepository {
	
	public void addReview(Review review);
	
	public List<Review> findAllReviewsByCourse(long courseId);
	

}
