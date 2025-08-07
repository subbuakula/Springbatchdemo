package com.app.springbatchdemo.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.springbatchdemo.service.EmployeeService;

@RestController
@RequestMapping("/datajob")
public class JobController 
{
	@Autowired
	private JobLauncher jobLauncher;
	@Autowired	
	private Job job;
	
	@PostMapping("/importEmployees")
	public ResponseEntity<String> addEmployeesFromCSVtoDB()
	{
		JobParameters jobParams = new JobParametersBuilder()
				.addLong("startAt", System.currentTimeMillis())
				.toJobParameters();		
		try {
			jobLauncher.run(job, jobParams);
			return new ResponseEntity<String>("Job executed successfully!!!", HttpStatus.OK);
		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
				| JobParametersInvalidException e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}		
	}	
}
