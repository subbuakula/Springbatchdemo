package com.app.springbatchdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Employee {

	@Id
	private String employeeId;
    private String firstName;
    private String lastName;
    private int age;
    private String email;
}
