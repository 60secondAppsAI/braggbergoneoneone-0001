package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.Exchange;
import com.braggbergoneoneone.dto.ExchangeDTO;
import com.braggbergoneoneone.dto.ExchangeSearchDTO;
import com.braggbergoneoneone.dto.ExchangePageDTO;
import com.braggbergoneoneone.dto.ExchangeConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ExchangeService extends GenericService<Exchange, Integer> {

	List<Exchange> findAll();

	ResultDTO addExchange(ExchangeDTO exchangeDTO, RequestDTO requestDTO);

	ResultDTO updateExchange(ExchangeDTO exchangeDTO, RequestDTO requestDTO);

    Page<Exchange> getAllExchanges(Pageable pageable);

    Page<Exchange> getAllExchanges(Specification<Exchange> spec, Pageable pageable);

	ResponseEntity<ExchangePageDTO> getExchanges(ExchangeSearchDTO exchangeSearchDTO);
	
	List<ExchangeDTO> convertExchangesToExchangeDTOs(List<Exchange> exchanges, ExchangeConvertCriteriaDTO convertCriteria);

	ExchangeDTO getExchangeDTOById(Integer exchangeId);







}





