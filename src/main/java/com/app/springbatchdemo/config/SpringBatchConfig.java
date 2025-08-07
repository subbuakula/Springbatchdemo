package com.app.springbatchdemo.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;

import com.app.springbatchdemo.joblistener.InsertIntoDBJoblistener;
import com.app.springbatchdemo.model.Employee;
import com.app.springbatchdemo.processor.EmployeeProcessor;
import com.app.springbatchdemo.repo.EmployeeDao;

@Configuration
@EnableBatchProcessing
//@AllArgsConstructor
public class SpringBatchConfig
{
//	private JobBuilder jobBuilderfactory;
//	private StepBuilder stepBuilderfactory;
	private JobRepository jobRepository;
	private EmployeeDao employeeRepo;
	private PlatformTransactionManager transactionManager;
	@Autowired
	public SpringBatchConfig(JobRepository jobRepository, EmployeeDao employeeRepo,
				PlatformTransactionManager transactionManager) {
	//		super();
			this.jobRepository = jobRepository;
			this.employeeRepo = employeeRepo;
			this.transactionManager = transactionManager;
		}

//	@Autowired
//	public SpringBatchConfig(JobBuilder jobBuilderfactory, StepBuilder stepBuilderfactory, EmployeeDao employeeRepo) {
////		super();
//		this.jobBuilderfactory = jobBuilderfactory;
//		this.stepBuilderfactory = stepBuilderfactory;
//		this.employeeRepo = employeeRepo;
//	}
//	
	@Bean
	@StepScope
	public FlatFileItemReader<Employee> reader()
	{
		FlatFileItemReader<Employee> itemReader = new FlatFileItemReader<Employee>();
		itemReader.setResource(new FileSystemResource("src/main/resources/employees.csv"));
		itemReader.setName("csvReader");
		itemReader.setLinesToSkip(1);
		itemReader.setLineMapper(lineMapper());
		return itemReader;
	}

	@Bean
	public LineMapper<Employee> lineMapper() {
		DefaultLineMapper<Employee> lineMapper = new DefaultLineMapper();
		
		DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
		lineTokenizer.setDelimiter(",");
		lineTokenizer.setStrict(false);
		lineTokenizer.setNames("employeeId","firstName","lastName","email","age");
		
		BeanWrapperFieldSetMapper<Employee> fieldSetMapper = new BeanWrapperFieldSetMapper<Employee>();
		fieldSetMapper.setTargetType(Employee.class);
		
		lineMapper.setLineTokenizer(lineTokenizer);
		lineMapper.setFieldSetMapper(fieldSetMapper);
		return lineMapper;
	}
	
	@Bean
	@StepScope
	public EmployeeProcessor processor()
	{
		return new EmployeeProcessor();
	}
	
	@Bean
	@StepScope	
	public RepositoryItemWriter<Employee> writer()
	{
		RepositoryItemWriter<Employee> itemwriter = new RepositoryItemWriter<Employee>();
		itemwriter.setRepository(employeeRepo);
		itemwriter.setMethodName("save");
		return itemwriter;
	}
	
	@Bean
	public Job dataJob()
	{
		return new JobBuilder("csvPersistancejob", jobRepository)
				.listener(insertIntoDBJoblistener()) 
				.flow(firstStep())
				.end()
				.build();
	}
	@Bean
	public Step firstStep()
	{
		return new StepBuilder("csv-step1", jobRepository)
				.<Employee,Employee>chunk(2,transactionManager)
				.reader(reader())
				.processor(processor())
				.writer(writer())
				.taskExecutor(taskExecutor())
				.build();
	}
	
	@Bean
	public InsertIntoDBJoblistener insertIntoDBJoblistener()
	{
		return new InsertIntoDBJoblistener();
	}
	
	@Bean
	public TaskExecutor taskExecutor()
	{
		SimpleAsyncTaskExecutor simpleAsyncTaskExecutor = new SimpleAsyncTaskExecutor();
		simpleAsyncTaskExecutor.setConcurrencyLimit(5);
		return simpleAsyncTaskExecutor;
	}
	
}
