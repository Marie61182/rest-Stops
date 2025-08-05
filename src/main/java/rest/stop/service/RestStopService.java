package rest.stop.service;

import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import rest.stop.controller.model.RestStopData;
import rest.stop.controller.model.RestStopData.FeatureData;
import rest.stop.controller.model.RestStopData.ReviewData;
import rest.stop.dao.FeatureDao;
import rest.stop.dao.RestStopDao;
import rest.stop.dao.ReviewDao;
import rest.stop.entity.Feature;
import rest.stop.entity.RestStop;
import rest.stop.entity.Review;

@Service
public class RestStopService {

// making instance variables, to be able to inject 

	@Autowired
	private RestStopDao restStopDao;

	@Autowired
	private FeatureDao featureDao;

	@Autowired
	private ReviewDao reviewDao;

	@Transactional(readOnly = false)

	public RestStopData saveRestStop(RestStopData restStopData) {
		Long restStopId = restStopData.getRestStopId();
		
		RestStop restStop = findOrCreateRestStop(restStopId);

		setFieldsInRestStop(restStop, restStopData);

		

		return new RestStopData(restStopDao.save(restStop));
	}

	private void setFieldsInRestStop(RestStop restStop, RestStopData restStopData) {
		restStop.setRestStopId(restStopData.getRestStopId());
		restStop.setInterstate(restStopData.getInterstate());
		restStop.setMileMarker(restStopData.getMileMarker());
		restStop.setState(restStopData.getState());
		restStop.setCountry(restStopData.getCountry());

	}

	private RestStop findOrCreateRestStop(Long restStopId) {
		RestStop restStop;

		if (Objects.isNull(restStopId)) {
			restStop = new RestStop();

		}

		else {
			restStop = findRestStopById(restStopId);
		}

		return restStop;
	}

	private RestStop findRestStopById(Long restStopId) {
		return restStopDao.findById(restStopId)
				.orElseThrow(() -> new NoSuchElementException("restStop with ID=" + restStopId + " was not found."));

	}

	@Transactional(readOnly = true)
	public List<RestStopData> retrieveAllRestStops() {
		List<RestStop> restStops = restStopDao.findAll();
		List<RestStopData> response = new LinkedList<>();

		for (RestStop restStop : restStops) {
			response.add(new RestStopData(restStop));
		}
		return response;

	}

	@Transactional(readOnly = true)
	public RestStopData retriveRestStopById(Long restStopId) {
		RestStop restStop = findRestStopById(restStopId);

		return new RestStopData(restStop);

	}

	@Transactional(readOnly = false)
	public void deleteRestStopById(Long restStopId) {
		RestStop restStop = findRestStopById(restStopId);
		restStopDao.delete(restStop);

	}

//writing the service method here and added the @transactional annotation 
	@Transactional(readOnly = false)
	public ReviewData saveReview(Long restStopId, ReviewData reviewData) {
		// finding the contributor by using the contributor id
		RestStop restStop = findRestStopById(restStopId);

		// this is a method so if you are inserting a pet park id wil be null and if you
		// updating it it needs to be read from the database otherwise jpa gets confused

		Review review = findOrCreateReview(reviewData.getReviewId(),restStopId);
		// setting the fields
		setReviewFields(review, reviewData);
		
		
		review.setRestStop(restStop);
		restStop.getReviews().add(review);

		// creating a new object variable

		Review dbReview = reviewDao.save(review);
		return new ReviewData(dbReview);
	}

	private void setReviewFields(Review review, ReviewData reviewData) {
		
		review.setReviewerName(reviewData.getReviewerName());
		review.setReviewId(reviewData.getReviewId());
		review.setComments(reviewData.getComments());
	}

	private Review findOrCreateReview(Long reviewId, Long restStopId) {
		Review review;

		if (Objects.isNull(reviewId)) {
			review = new Review();

		}

		else {
			review = findReviewById(reviewId, restStopId);
		}

		return review;

	}

	private Review findReviewById(Long reviewId, Long restStopId) {
		Review review = reviewDao.findById(reviewId)
				.orElseThrow(() -> new NoSuchElementException("review with ID=" + reviewId + " does not exist."));
		if(review.getRestStop().getRestStopId()!= restStopId) {
			
			throw new IllegalArgumentException("Review with Id =" + reviewId + "is not for rest stop with Id =" + restStopId);
		}
		return review;
	}
	@Transactional(readOnly = false)

	public FeatureData saveFeature(FeatureData featureData) {
		Long featureId = featureData.getFeatureId();
		
		Feature feature = findOrCreateFeature(featureId);

		setFieldsInFeature(feature, featureData);

		

		return new FeatureData(featureDao.save(feature));
	}

	private void setFieldsInFeature(Feature feature, FeatureData featureData) {
		feature.setFeatureId(featureData.getFeatureId());
		feature.setFeatureName(featureData.getFeatureName());
		

	}

	private Feature findOrCreateFeature(Long featureId) {
		Feature feature;

		if (Objects.isNull(featureId)) {
			feature = new Feature();

		}

		else {
			feature = findFeatureById(featureId);
		}

		return feature;
	}

	private Feature findFeatureById(Long featureId) {
		return featureDao.findById(featureId)
				.orElseThrow(() -> new NoSuchElementException("feature with ID=" + featureId + " was not found."));

	}
	
	@Transactional(readOnly = true)
	public FeatureData retrieveFeatureById(Long featureId) {
	
		Feature feature = findFeatureById(featureId);

		return new FeatureData(feature);
	}
	
	
@Transactional(readOnly = false)
	public void addingFeatureToRestStop(Long restStopId, Long featureId) {
	RestStop restStop = findRestStopById(restStopId);
	Feature feature = findFeatureById(featureId);
 	feature.getRestStops().add(restStop);
 	restStop.getFeatures().add(feature);
 	
}





}
