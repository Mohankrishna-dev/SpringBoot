package com.mohan.MohanSpringBoot2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mohan.MohanSpringBoot2.EmployeeRepository.EmployeeRepository;
import com.mohan.MohanSpringBoot2.dao.Employee;

@RestController
//@RequestMapping("/home")
@RequestMapping("/employees")
public class EmployeeController {
//	@GetMapping("/")
//	public String home() {
//		return "Spring Class Hello";
//	}
//	@GetMapping("/mohan")
//	public String home1() {
//		return "Hello Mohan Krsihna kavanuru";
//	}
	@Autowired
	private EmployeeRepository repo;
	
	// Add one Employee
	@PostMapping("/add")
	public Employee addemp(@RequestBody Employee emp) {
		return repo.save(emp);
	}
	
	// add multiple employees at once
	@PostMapping("/addMore")
	public List<Employee> addemps(@RequestBody List<Employee> emps){
		return repo.saveAll(emps);
	}
	// Get all Employees
	@GetMapping("/all")
	public List<Employee> getAll(){
		return repo.findAll();
		}
	// Updating the data in mysql
	//@putMapping("/update") this one also can work
	@GetMapping("/update")
	public Employee updateemp(@RequestBody Employee emps1) {
		return repo.save(emps1);
	}
	// find data by using id
	@GetMapping("/{id}")
	public Employee getempid(@PathVariable int id) {
		return repo.findById(id).orElse(null);
	}
	// delete the data in the table
	@DeleteMapping("/delete/{id}")
	public String deleteemp(@PathVariable int id) {
		repo.deleteById(id);
		return "Employee with id" + id+ "deleted Sucessfully";
	}
}
