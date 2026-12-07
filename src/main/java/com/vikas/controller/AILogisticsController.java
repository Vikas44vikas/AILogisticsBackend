package com.vikas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vikas.service.AILogisticsService;


@RestController
public class AILogisticsController {
	
	@Autowired
	AILogisticsService aiLogisticsService;
	

	@PutMapping("/updatePassword")
	public boolean updatePassword(@RequestBody List<String> data) {
		return aiLogisticsService.updatePassword(data);
	}
}
