package com.mohan.MohanSpringBoot2.dao;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int emp_id;
//	@Column(name="emp_names")
	private String emp_name;
	private String emp_email;
	private String emp_password;
	private String emp_org;
	private String emp_add;
}
