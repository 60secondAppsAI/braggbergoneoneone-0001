package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.Trader;
import com.braggbergoneoneone.dto.TraderDTO;
import com.braggbergoneoneone.dto.TraderSearchDTO;
import com.braggbergoneoneone.dto.TraderPageDTO;
import com.braggbergoneoneone.dto.TraderConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TraderService extends GenericService<Trader, Integer> {

	List<Trader> findAll();

	ResultDTO addTrader(TraderDTO traderDTO, RequestDTO requestDTO);

	ResultDTO updateTrader(TraderDTO traderDTO, RequestDTO requestDTO);

    Page<Trader> getAllTraders(Pageable pageable);

    Page<Trader> getAllTraders(Specification<Trader> spec, Pageable pageable);

	ResponseEntity<TraderPageDTO> getTraders(TraderSearchDTO traderSearchDTO);
	
	List<TraderDTO> convertTradersToTraderDTOs(List<Trader> traders, TraderConvertCriteriaDTO convertCriteria);

	TraderDTO getTraderDTOById(Integer traderId);







}





