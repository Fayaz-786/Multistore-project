package com.technoelevate.productcategorymanagementsystem.dto;

import javax.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VariationsDTO {

	private Integer variationId;
	@NotBlank(message = "variation title not be empty")
	private String variationTitle;

}
