package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.Analyst;
import com.braggbergoneoneone.dto.AnalystDTO;
import com.braggbergoneoneone.dto.AnalystSearchDTO;
import com.braggbergoneoneone.dto.AnalystPageDTO;
import com.braggbergoneoneone.dto.AnalystConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AnalystService extends GenericService<Analyst, Integer> {

	List<Analyst> findAll();

	ResultDTO addAnalyst(AnalystDTO analystDTO, RequestDTO requestDTO);

	ResultDTO updateAnalyst(AnalystDTO analystDTO, RequestDTO requestDTO);

    Page<Analyst> getAllAnalysts(Pageable pageable);

    Page<Analyst> getAllAnalysts(Specification<Analyst> spec, Pageable pageable);

	ResponseEntity<AnalystPageDTO> getAnalysts(AnalystSearchDTO analystSearchDTO);
	
	List<AnalystDTO> convertAnalystsToAnalystDTOs(List<Analyst> analysts, AnalystConvertCriteriaDTO convertCriteria);

	AnalystDTO getAnalystDTOById(Integer analystId);







}





