package com.app.springbatchdemo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.springbatchdemo.repo.EmployeeDao;
import com.app.springbatchdemo.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeDao repo;
	
	@Override
	public String deleteEmployees() 
	{
		if(!repo.findAll().isEmpty())
		{
			repo.deleteAll();
			return "All records deleted successfully...!!!";			
		}
		else
			return "No records are there to be deleted...!!!";
	}

}
