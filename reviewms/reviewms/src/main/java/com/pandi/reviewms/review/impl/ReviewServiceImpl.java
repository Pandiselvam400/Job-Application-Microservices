package com.pandi.reviewms.review.impl;


import com.pandi.reviewms.review.Review;
import com.pandi.reviewms.review.ReviewRepository;
import com.pandi.reviewms.review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
	
	private ReviewRepository rrp;
	
	public ReviewServiceImpl(ReviewRepository rrp) {
		this.rrp = rrp;
	}

	@Override
	public List<Review> getAllReviews(Long companyId) {
		// TODO Auto-generated method stub
		List<Review> reviews =rrp.findByCompanyId(companyId);
		return reviews;
	}

	@Override
	public boolean addReview(Long companyId, Review review) {
		// TODO Auto-generated method stub

		if(companyId!=null && review != null) {
			review.setCompanyId(companyId);
			rrp.save(review);
			return true;
		}else {
			return false;
		}
		
	}

	@Override
	public Review getReview(Long reviewId) {
		// TODO Auto-generated method stub
		return rrp.findById(reviewId).orElse(null);
	}

	@Override
	public boolean updateReview(Long reviewId, Review updatedReview) {
		// TODO Auto-generated method stub
		Review review=rrp.findById(reviewId).orElse(null);
		if(review != null) {
			review.setTitle(updatedReview.getTitle());
			review.setCompanyId(updatedReview.getCompanyId());
			review.setDescription(updatedReview.getDescription());
			review.setRating(updatedReview.getRating());
			rrp.save(review);
			return true;
		}else {
			return false;
		}
		
	}

	@Override
	public boolean deleteReview(Long reviewId) {
		// TODO Auto-generated method stub
		Review review=rrp.findById(reviewId).orElse(null);
		if(review != null) {
			rrp.delete(review);
			return true;
		}else {
			return false;
		}
	}
	
	
}
