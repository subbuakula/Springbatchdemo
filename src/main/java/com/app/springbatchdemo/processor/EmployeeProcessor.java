package com.app.springbatchdemo.processor;

import org.springframework.batch.item.ItemProcessor;

import com.app.springbatchdemo.model.Employee;

public class EmployeeProcessor implements ItemProcessor<Employee, Employee>{

	@Override
	public Employee process(Employee item) throws Exception {

		return item;
	}

}
