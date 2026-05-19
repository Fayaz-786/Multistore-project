package com.technoelevate.productcategorymanagementsystem.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Departments")
public class Departments {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer departmentId;

	@Column(name = "department_title")
	private String departmentTitle;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "departments")
	@JsonManagedReference(value = "Departments-Products")
	private List<Products> products;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "departments")
	@JsonManagedReference(value = "Departments-Categories")
	private List<Categories> categories;
	
	

}
