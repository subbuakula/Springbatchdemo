/**
 * 
 */
package com.app.springbatchdemo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.springbatchdemo.model.Employee;

/**
 * @author Subrahmanyam Akula
 *
 */
public interface EmployeeDao extends JpaRepository<Employee, Integer> {

}
