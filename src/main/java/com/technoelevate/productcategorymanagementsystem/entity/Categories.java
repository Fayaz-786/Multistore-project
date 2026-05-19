package com.technoelevate.productcategorymanagementsystem.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity 
@Table(name = "Categories")
public class Categories {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer categoryId;

	@Column(name = "category_title")
	private String categoryTitle;
	@ManyToOne(cascade = CascadeType.PERSIST)
	@JsonBackReference(value = "Departments-Categories")
	private Departments departments;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "categories")
	@JsonManagedReference(value = "Categories-Products")
	private List<Products> products;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "categories")
	@JsonManagedReference(value = "Categories-VariationTypes")
	private List<VariationTypes> variationTypes;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "categories")
	@JsonManagedReference(value = "Categories-OptionTypes")
	private List<OptionTypes> optionTypes;

}
