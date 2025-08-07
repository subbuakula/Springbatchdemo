package com.app.springbatchdemo.joblistener;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class InsertIntoDBJoblistener implements JobExecutionListener 
{
	@Override
	public void beforeJob(JobExecution jobExecution) 
	{
		System.out.println("Before Insert Into DB Job execution.: "+jobExecution.getClass().getName());
	}
	@Override
	public void afterJob(JobExecution jobExecution) 
	{
		System.out.println("After Insert Into DB Job execution."+jobExecution.getClass().getName());

	}
}
