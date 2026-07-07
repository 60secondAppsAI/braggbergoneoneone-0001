package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.Market;
import com.braggbergoneoneone.dto.MarketDTO;
import com.braggbergoneoneone.dto.MarketSearchDTO;
import com.braggbergoneoneone.dto.MarketPageDTO;
import com.braggbergoneoneone.dto.MarketConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MarketService extends GenericService<Market, Integer> {

	List<Market> findAll();

	ResultDTO addMarket(MarketDTO marketDTO, RequestDTO requestDTO);

	ResultDTO updateMarket(MarketDTO marketDTO, RequestDTO requestDTO);

    Page<Market> getAllMarkets(Pageable pageable);

    Page<Market> getAllMarkets(Specification<Market> spec, Pageable pageable);

	ResponseEntity<MarketPageDTO> getMarkets(MarketSearchDTO marketSearchDTO);
	
	List<MarketDTO> convertMarketsToMarketDTOs(List<Market> markets, MarketConvertCriteriaDTO convertCriteria);

	MarketDTO getMarketDTOById(Integer marketId);







}





