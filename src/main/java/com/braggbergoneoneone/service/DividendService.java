package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.Dividend;
import com.braggbergoneoneone.dto.DividendDTO;
import com.braggbergoneoneone.dto.DividendSearchDTO;
import com.braggbergoneoneone.dto.DividendPageDTO;
import com.braggbergoneoneone.dto.DividendConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DividendService extends GenericService<Dividend, Integer> {

	List<Dividend> findAll();

	ResultDTO addDividend(DividendDTO dividendDTO, RequestDTO requestDTO);

	ResultDTO updateDividend(DividendDTO dividendDTO, RequestDTO requestDTO);

    Page<Dividend> getAllDividends(Pageable pageable);

    Page<Dividend> getAllDividends(Specification<Dividend> spec, Pageable pageable);

	ResponseEntity<DividendPageDTO> getDividends(DividendSearchDTO dividendSearchDTO);
	
	List<DividendDTO> convertDividendsToDividendDTOs(List<Dividend> dividends, DividendConvertCriteriaDTO convertCriteria);

	DividendDTO getDividendDTOById(Integer dividendId);







}





