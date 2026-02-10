package com.dinant.rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/expedientes")
public class ExpedientesController {
	
	@GetMapping("/getExpedientes")
	public String getExpedientes() {
		return "Hello world from expedientes";
	}
	
}
