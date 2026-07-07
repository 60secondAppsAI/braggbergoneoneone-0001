package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.MarketExchange;
import com.braggbergoneoneone.dto.MarketExchangeDTO;
import com.braggbergoneoneone.dto.MarketExchangeSearchDTO;
import com.braggbergoneoneone.dto.MarketExchangePageDTO;
import com.braggbergoneoneone.dto.MarketExchangeConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MarketExchangeService extends GenericService<MarketExchange, Integer> {

	List<MarketExchange> findAll();

	ResultDTO addMarketExchange(MarketExchangeDTO marketExchangeDTO, RequestDTO requestDTO);

	ResultDTO updateMarketExchange(MarketExchangeDTO marketExchangeDTO, RequestDTO requestDTO);

    Page<MarketExchange> getAllMarketExchanges(Pageable pageable);

    Page<MarketExchange> getAllMarketExchanges(Specification<MarketExchange> spec, Pageable pageable);

	ResponseEntity<MarketExchangePageDTO> getMarketExchanges(MarketExchangeSearchDTO marketExchangeSearchDTO);
	
	List<MarketExchangeDTO> convertMarketExchangesToMarketExchangeDTOs(List<MarketExchange> marketExchanges, MarketExchangeConvertCriteriaDTO convertCriteria);

	MarketExchangeDTO getMarketExchangeDTOById(Integer marketExchangeId);







}





