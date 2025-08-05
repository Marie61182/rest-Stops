package rest.stop.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import rest.stop.entity.RestStop;

public interface RestStopDao extends JpaRepository<RestStop, Long> {

}
