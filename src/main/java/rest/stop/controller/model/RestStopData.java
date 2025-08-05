package rest.stop.controller.model;

import java.util.HashSet;
import java.util.Set;

import lombok.Data;
import lombok.NoArgsConstructor;
import rest.stop.entity.Feature;
import rest.stop.entity.RestStop;
import rest.stop.entity.Review;

//@data creates getters and setters for us
@Data
@NoArgsConstructor
public class RestStopData {
	
	
	private Long restStopId;
	private String interstate;
	private String mileMarker;
	private String state;
	private String country;
	
	
	private Set<ReviewData> reviews = new HashSet<>();
	private Set <FeatureData> features = new HashSet<>();

//this is a constructor	
	public RestStopData(RestStop restStop) {
		restStopId = restStop.getRestStopId();
		interstate = restStop.getInterstate();
		mileMarker = restStop.getMileMarker();
		state = restStop.getState();
		country = restStop.getCountry();
	
		for (Review review : restStop.getReviews()) {
			reviews.add(new ReviewData(review));
		}
	
		for(Feature feature : restStop.getFeatures()) {
			features.add(new FeatureData(feature));
			
		}
	
	}

@Data
@NoArgsConstructor
	public static class ReviewData{
	private Long reviewId;
	private String reviewerName;
	private String comments;
		
		

		public ReviewData(Review review){
			reviewId = review.getReviewId();
			reviewerName = review.getReviewerName();
			comments = review.getComments();
		
		}
		
	}
@Data
@NoArgsConstructor
public static class FeatureData {
		private Long featureId;
		private String featureName;
		
public FeatureData(Feature feature){
			featureId = feature.getFeatureId();
			featureName = feature.getFeatureName();
		}
		
		
	}
}
	


