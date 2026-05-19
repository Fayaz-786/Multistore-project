package com.technoelevate.productcategorymanagementsystem.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Product_variations")
public class ProductVariations {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "product_variation_id")
	private Integer productVariationId;

	@ManyToOne(cascade = CascadeType.PERSIST)
	@JsonBackReference(value = "Product-ProductVariations")
	private Products products;

	@ManyToOne(cascade = CascadeType.PERSIST)
	@JsonBackReference(value = "Variations-ProductVariations")
	private Variations variations;

	@ManyToMany(cascade = CascadeType.ALL)
	private List<Options> options;

}
