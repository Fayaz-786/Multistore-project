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

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "Variations")
public class Variations {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "variation_id")
	private Integer variationId;

	@Column(name = "variation_title")
	private String variationTitle;

	@ManyToOne(cascade = CascadeType.PERSIST)
	@JsonBackReference(value = "VariationTypes-Variations")
	private VariationTypes variationTypes;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "variations")
	@JsonManagedReference(value = "Variations-ProductVariations")
	private List<ProductVariations> productVariations;

}
