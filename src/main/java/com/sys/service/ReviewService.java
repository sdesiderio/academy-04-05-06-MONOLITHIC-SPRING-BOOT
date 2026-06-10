package com.sys.service;

import com.sys.entity.Review;

public interface ReviewService {
	
	public void saveOrUpdateReviewCheck(Review review);
	
	public void findReviewsByCourseCheck(int courseId);

}
