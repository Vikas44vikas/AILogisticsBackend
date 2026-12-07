package com.vikas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vikas.entity.Driver;
import com.vikas.service.DriverService;


@RestController
@RequestMapping("/driver")
public class DriverController {
	
	@Autowired
	DriverService driverService;
	
	@PostMapping("/register")
	public boolean register(@RequestBody Driver driver) {
		return driverService.register(driver);
	}
	@GetMapping("/findByEmail/{email}")
	public Driver findByEmail(@PathVariable String email) {
		return driverService.findByEmail(email);
	}
	@PutMapping("/setStatus/{status}/{email}")
	public boolean setStatus(@PathVariable String status,@PathVariable String email) {
		return driverService.setStatus(status,email);
	}
	@PutMapping("/setRideStatus/{email}")
	public String setRideStatus(@PathVariable String email) {
		return driverService.setRideStatus(email);
	}
	@GetMapping("/findByCity/{city}")
	public List<Driver> findByCity(@PathVariable String city) {
		return driverService.findByCity(city);
	}
	@GetMapping("/findAllByCityAndRideStatus/{city}/{rideStatus}")
	public List<Driver> findAllByCityAndRideStatus(@PathVariable String city,@PathVariable String rideStatus) {
		return driverService.findAllByCityAndRideStatus(city,rideStatus);
	}
	@GetMapping("/findAllByCityAndStatusAndRideStatus/{city}/{status}/{rideStatus}")
	public List<Driver> findAllByCityAndStatusAndRideStatus(@PathVariable String city,@PathVariable String status,@PathVariable String rideStatus) {
		return driverService.findAllByCityAndStatusAndRideStatus(city,status,rideStatus);
	}
}
