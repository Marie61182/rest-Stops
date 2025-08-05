package rest.stop.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import rest.stop.entity.Feature;

public interface FeatureDao extends JpaRepository<Feature, Long> {


}
