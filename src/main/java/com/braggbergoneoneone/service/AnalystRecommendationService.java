package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.AnalystRecommendation;
import com.braggbergoneoneone.dto.AnalystRecommendationDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationSearchDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationPageDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AnalystRecommendationService extends GenericService<AnalystRecommendation, Integer> {

	List<AnalystRecommendation> findAll();

	ResultDTO addAnalystRecommendation(AnalystRecommendationDTO analystRecommendationDTO, RequestDTO requestDTO);

	ResultDTO updateAnalystRecommendation(AnalystRecommendationDTO analystRecommendationDTO, RequestDTO requestDTO);

    Page<AnalystRecommendation> getAllAnalystRecommendations(Pageable pageable);

    Page<AnalystRecommendation> getAllAnalystRecommendations(Specification<AnalystRecommendation> spec, Pageable pageable);

	ResponseEntity<AnalystRecommendationPageDTO> getAnalystRecommendations(AnalystRecommendationSearchDTO analystRecommendationSearchDTO);
	
	List<AnalystRecommendationDTO> convertAnalystRecommendationsToAnalystRecommendationDTOs(List<AnalystRecommendation> analystRecommendations, AnalystRecommendationConvertCriteriaDTO convertCriteria);

	AnalystRecommendationDTO getAnalystRecommendationDTOById(Integer analystRecommendationId);







}





