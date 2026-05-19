package com.technoelevate.productcategorymanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.technoelevate.productcategorymanagementsystem.constant.VariationTypesConstant;
import com.technoelevate.productcategorymanagementsystem.dto.ResponseDTO;
import com.technoelevate.productcategorymanagementsystem.dto.VariationTypesDTO;
import com.technoelevate.productcategorymanagementsystem.service.VariationTypesService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/v1")
public class VariationTypesController {

	@Autowired
	private VariationTypesService variationTypesService;

	@PostMapping("/registerVariationTypes")
	public ResponseEntity<ResponseDTO> register(@RequestBody VariationTypesDTO variationTypesDTO) {
		log.info(VariationTypesConstant.ENTERED_INTO_REGISTER_VARIATION_TYPE_OF__CONTROLLER);

		return ResponseEntity.ok(new ResponseDTO(false, VariationTypesConstant.SUCCESS,
				variationTypesService.register(variationTypesDTO)));
	}

	@GetMapping("/getVariationTypes")
	public ResponseEntity<ResponseDTO> getOption() {
		log.info(VariationTypesConstant.ENTERED_INTO_GET_VARIATION_TYPE_OF__CONTROLLER);
		return ResponseEntity.ok(new ResponseDTO(false, VariationTypesConstant.GET_VARIATION_TYPES,
				variationTypesService.getVariationTypes()));

	}

	@PutMapping("/updateVariationTypes")
	public ResponseEntity<ResponseDTO> updateOption(@RequestBody VariationTypesDTO variationTypesDTO) {
		log.info(VariationTypesConstant.ENTERED_INTO_UPDATE_VARIATION_TYPE_OF__CONTROLLER);
		return ResponseEntity.ok(new ResponseDTO(false, VariationTypesConstant.UPDATE_SUCCESSFULLY,
				variationTypesService.updateVariationTypes(variationTypesDTO)));

	}

	@DeleteMapping("/deleteVariationTypes/{id}")
	public ResponseEntity<ResponseDTO> deleteOption(@PathVariable Integer id) {
		log.info(VariationTypesConstant.ENTERED_INTO_DELETE_VARIATION_TYPE_OF__CONTROLLER);
		return ResponseEntity.ok(new ResponseDTO(false, VariationTypesConstant.DELETE_SUCCESSFULLY,
				variationTypesService.deleteVariationTypes(id)));

	}

}
