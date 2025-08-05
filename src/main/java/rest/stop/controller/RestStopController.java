package rest.stop.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import rest.stop.controller.model.RestStopData;
import rest.stop.controller.model.RestStopData.FeatureData;
import rest.stop.controller.model.RestStopData.ReviewData;
import rest.stop.service.RestStopService;

//telling spring this is a rest controller, this expects Json and returns Json, and 200 
@RestController

//tells how to map uri's, telling "spring" that every method coming in to this class must start with Rest Stop
// this is the end point
@RequestMapping("/rest_stop")
@Slf4j 


public class RestStopController {
	@Autowired
	private RestStopService restStopService;

// this method will create a restStop
	@PostMapping
	
//@requestbody tells SpringBoot that Json is in the body 	
	public RestStopData insertRestStop(
			@RequestBody RestStopData restStopData) { 
		log.info("Creating review {}", restStopData);
		return restStopService.saveRestStop(restStopData);
	}
	
	@PutMapping("/restStop/{restStopId}")
	public RestStopData updateRestStop(@PathVariable Long restStopId, 
		@RequestBody RestStopData restStopData) {
		restStopData.setRestStopId(restStopId);
	log.info("Updating rest stop {}", restStopData);
	return restStopService.saveRestStop(restStopData);
	}
	
	@GetMapping("/restStop")
	public List<RestStopData>retrieveAllRestStops(){
	log.info("Retrieve all Rest Stops called.");
	return restStopService.retrieveAllRestStops();
	
	}

@GetMapping("/restStop/{restStopId}")
public RestStopData	 retrieveRestStopById(@PathVariable Long restStopId) {
	log.info("Retrieving Rest Stop with ID={}", restStopId);
	return restStopService.retriveRestStopById(restStopId);

}
@PostMapping("/feature")
public FeatureData insertFeature(
		@RequestBody FeatureData featureData) {
	
	log.info("Creating feature {}", featureData);
		return restStopService.saveFeature(featureData);
}

@PutMapping("/feature/{featureId}")
public FeatureData updateFeature(@PathVariable Long featureId, 
	@RequestBody FeatureData featureData) {
	featureData.setFeatureId(featureId);
log.info("Updating feature {}", featureData);
return restStopService.saveFeature(featureData);
}

@GetMapping("/feature/{featureId}")
public FeatureData retrieveFeatureById(@PathVariable Long featureId) {
	log.info("Retrieving Feature with ID={}", featureId);
	return restStopService.retrieveFeatureById(featureId);

}


// here is the delete rest stop method, with an exception
@DeleteMapping("/restStop")
public void deleteAllRestStops() {
	log.info("Attempting to delete all Rest Stops");
	throw new UnsupportedOperationException(
			"Deleting all Rest Stops is not allowed");

	}

@DeleteMapping("/restStop/{restStopId}")
public Map<String, String> deleteRestStopById(
		@PathVariable Long restStopId) {
	log.info("Deleting rest Stop with ID={} ", restStopId);

	restStopService.deleteRestStopById(restStopId);
	
	return Map.of("message", "Deletion of Rest Stop with ID=" + restStopId
			+ "was successful.");
}

//remember PostMapping means Create, we are creating a review here
	@PostMapping("/restStop/{restStopId}/review")
	@ResponseStatus(code = HttpStatus.CREATED)
	
	// Controller Method creates review returns review data, @requestbody is the Json payload
	public ReviewData insertReview(@PathVariable Long restStopId, 
			@RequestBody ReviewData reviewData) {
		
		log.info("Creating review {} for restStop with ID={}", reviewData,
				restStopId);
		
		// needed to return a review data object, you do that by calling the service, pass in restStopId and reviewData
		// then resolve the  red squigllies by writing the method saveReview
		return restStopService.saveReview(restStopId, reviewData);
	}
	@PostMapping("restStop/{restStopId}/feature/{featureId}")
	public Map<String, String> addFeatureToRestStop(
			@PathVariable Long restStopId, @PathVariable Long featureId ) {
		log.info("Adding feature with ID= {} to rest Stop with ID={} ", featureId, restStopId);

		restStopService.addingFeatureToRestStop(restStopId, featureId);
		
		return Map.of("message", "Feature with ID= " + featureId + " was added to Rest Stop with ID=" + restStopId);

	}



}
