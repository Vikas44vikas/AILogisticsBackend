package com.vikas.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vikas.entity.Driver;

@Repository
public interface DriverRepo extends JpaRepository<Driver, String>{

	List<Driver> findAllByStatus(String status);

	List<Driver> findAllByCity(String city);

	List<Driver> findAllByCityAndRideStatus(String city, String rideStatus);

	List<Driver> findAllByCityAndStatusAndRideStatus(String city, String status, String rideStatus);

}
