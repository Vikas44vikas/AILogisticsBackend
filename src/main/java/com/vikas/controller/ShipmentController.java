package com.vikas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vikas.entity.Shipment;
import com.vikas.service.CustomerService;
import com.vikas.service.ShipmentService;


@RestController
@RequestMapping("/shipment")
public class ShipmentController {
	
	@Autowired
	CustomerService customerService;
	@Autowired
	ShipmentService shipmentService;

	@GetMapping("/getAllShipments")
	public List<Shipment> getAllShipments() {
		return shipmentService.getAllShipments();
	}
	@GetMapping("/getAllShipmentByCustomer_id/{customer_id}/{status}")
	public List<Shipment> getAllShipmentByCustomer_id(@PathVariable String customer_id,@PathVariable String status) {
		if(status.equalsIgnoreCase("All"))
			return shipmentService.getAllShipmentByCustomer_id(customer_id);
		return shipmentService.getAllShipmentByCustomer_idAndStatus(customer_id,status);
	}
	@GetMapping("/getAllShipmentByDriver_id/{driver_id}/{status}")
	public List<Shipment> getAllShipmentByDriver_id(@PathVariable String driver_id,@PathVariable String status) {
		if(status.equalsIgnoreCase("All"))
			return shipmentService.getAllShipmentByDriver_id(driver_id);
		return shipmentService.getAllShipmentByDriver_idAndStatus(driver_id,status);
	}
	@GetMapping("/getShipmentById/{id}")
	public Shipment getShipmentById(@PathVariable Long id) {
		return shipmentService.findById(id);
	}
	@PutMapping("/setStatus/{status}/{id}")
	public boolean setStatus(@PathVariable String status,@PathVariable Long id) {
		return shipmentService.setStatus(status,id);
	}
	@PutMapping("/updateLocation/{current_latitude}/{current_longitude}/{id}")
	public boolean updateLocation(@PathVariable double current_latitude,@PathVariable double current_longitude,@PathVariable Long id) {
		return shipmentService.updateLocation(current_latitude,current_longitude,id);
	}
}
