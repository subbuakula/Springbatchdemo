package com.app.springbatchdemo.steplistener;

import org.springframework.batch.core.ItemReadListener;
import org.springframework.batch.item.ItemReader;

import com.app.springbatchdemo.model.Employee;

public class StepReaderListener implements ItemReadListener<Employee> 
{
	@Override
	public void beforeRead() 
	{
		System.out.println("Before reading the data.");
	}

	@Override
	public void afterRead(Employee e) 
	{
		System.out.println("Before reading the data.");
	}

	@Override
	public void onReadError(Exception ex) 
	{
		System.out.println("Exception occured while processing the data."+ex.getMessage());
	}

	

	
}
