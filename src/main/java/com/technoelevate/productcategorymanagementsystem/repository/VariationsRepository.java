package com.technoelevate.productcategorymanagementsystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technoelevate.productcategorymanagementsystem.entity.Variations;

public interface VariationsRepository extends JpaRepository<Variations, Integer> {


	Optional<Variations> findByVariationId(Integer variationId);

}
