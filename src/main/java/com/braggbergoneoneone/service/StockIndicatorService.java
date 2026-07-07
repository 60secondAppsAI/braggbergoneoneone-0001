package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.StockIndicator;
import com.braggbergoneoneone.dto.StockIndicatorDTO;
import com.braggbergoneoneone.dto.StockIndicatorSearchDTO;
import com.braggbergoneoneone.dto.StockIndicatorPageDTO;
import com.braggbergoneoneone.dto.StockIndicatorConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StockIndicatorService extends GenericService<StockIndicator, Integer> {

	List<StockIndicator> findAll();

	ResultDTO addStockIndicator(StockIndicatorDTO stockIndicatorDTO, RequestDTO requestDTO);

	ResultDTO updateStockIndicator(StockIndicatorDTO stockIndicatorDTO, RequestDTO requestDTO);

    Page<StockIndicator> getAllStockIndicators(Pageable pageable);

    Page<StockIndicator> getAllStockIndicators(Specification<StockIndicator> spec, Pageable pageable);

	ResponseEntity<StockIndicatorPageDTO> getStockIndicators(StockIndicatorSearchDTO stockIndicatorSearchDTO);
	
	List<StockIndicatorDTO> convertStockIndicatorsToStockIndicatorDTOs(List<StockIndicator> stockIndicators, StockIndicatorConvertCriteriaDTO convertCriteria);

	StockIndicatorDTO getStockIndicatorDTOById(Integer stockIndicatorId);







}





