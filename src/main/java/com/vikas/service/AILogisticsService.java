package com.vikas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vikas.entity.Customer;
import com.vikas.entity.Driver;
import com.vikas.repo.CustomerRepo;
import com.vikas.repo.DriverRepo;

@Service
public class AILogisticsService {

	@Autowired
	private DriverRepo driverRepo;
	@Autowired
	private CustomerRepo customerRepo;

	public boolean updatePassword(List<String> data) {
		String email=data.get(0);
		String password=data.get(1);
		if(driverRepo.findById(email).orElse(null)!=null) {
			Driver d=driverRepo.findById(email).orElse(null);
			d.setPassword(password);
			driverRepo.save(d);
		}else {
			Customer c=customerRepo.findById(email).orElse(null);
			c.setPassword(password);
			customerRepo.save(c);
		}
		return true;
	}
	
}
