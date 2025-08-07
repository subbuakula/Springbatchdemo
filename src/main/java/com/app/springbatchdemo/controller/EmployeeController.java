package com.app.springbatchdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.springbatchdemo.service.EmployeeService;

@RestController
@RequestMapping("/curdoper")
public class EmployeeController 
{
	@Autowired
	private EmployeeService service;
	
	@DeleteMapping("/deleteEmployees")
	public ResponseEntity<String> deleteEmployees()
	{
		return new ResponseEntity<String>(service.deleteEmployees(),HttpStatus.OK);
	}
}
