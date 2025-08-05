package rest.stop.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import rest.stop.entity.Review;

public interface ReviewDao extends JpaRepository<Review, Long> {

}
