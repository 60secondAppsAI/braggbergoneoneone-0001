package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.EconomicIndicator;
import com.braggbergoneoneone.dto.EconomicIndicatorDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorSearchDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorPageDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EconomicIndicatorService extends GenericService<EconomicIndicator, Integer> {

	List<EconomicIndicator> findAll();

	ResultDTO addEconomicIndicator(EconomicIndicatorDTO economicIndicatorDTO, RequestDTO requestDTO);

	ResultDTO updateEconomicIndicator(EconomicIndicatorDTO economicIndicatorDTO, RequestDTO requestDTO);

    Page<EconomicIndicator> getAllEconomicIndicators(Pageable pageable);

    Page<EconomicIndicator> getAllEconomicIndicators(Specification<EconomicIndicator> spec, Pageable pageable);

	ResponseEntity<EconomicIndicatorPageDTO> getEconomicIndicators(EconomicIndicatorSearchDTO economicIndicatorSearchDTO);
	
	List<EconomicIndicatorDTO> convertEconomicIndicatorsToEconomicIndicatorDTOs(List<EconomicIndicator> economicIndicators, EconomicIndicatorConvertCriteriaDTO convertCriteria);

	EconomicIndicatorDTO getEconomicIndicatorDTOById(Integer economicIndicatorId);







}





