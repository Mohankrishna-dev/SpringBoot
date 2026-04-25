package com.mohan.MohanSpringBoot2.EmployeeRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mohan.MohanSpringBoot2.dao.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

}