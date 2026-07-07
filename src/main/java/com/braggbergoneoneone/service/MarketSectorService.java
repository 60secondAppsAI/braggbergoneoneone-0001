package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.MarketSector;
import com.braggbergoneoneone.dto.MarketSectorDTO;
import com.braggbergoneoneone.dto.MarketSectorSearchDTO;
import com.braggbergoneoneone.dto.MarketSectorPageDTO;
import com.braggbergoneoneone.dto.MarketSectorConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MarketSectorService extends GenericService<MarketSector, Integer> {

	List<MarketSector> findAll();

	ResultDTO addMarketSector(MarketSectorDTO marketSectorDTO, RequestDTO requestDTO);

	ResultDTO updateMarketSector(MarketSectorDTO marketSectorDTO, RequestDTO requestDTO);

    Page<MarketSector> getAllMarketSectors(Pageable pageable);

    Page<MarketSector> getAllMarketSectors(Specification<MarketSector> spec, Pageable pageable);

	ResponseEntity<MarketSectorPageDTO> getMarketSectors(MarketSectorSearchDTO marketSectorSearchDTO);
	
	List<MarketSectorDTO> convertMarketSectorsToMarketSectorDTOs(List<MarketSector> marketSectors, MarketSectorConvertCriteriaDTO convertCriteria);

	MarketSectorDTO getMarketSectorDTOById(Integer marketSectorId);







}





