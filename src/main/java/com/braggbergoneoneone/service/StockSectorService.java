package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.StockSector;
import com.braggbergoneoneone.dto.StockSectorDTO;
import com.braggbergoneoneone.dto.StockSectorSearchDTO;
import com.braggbergoneoneone.dto.StockSectorPageDTO;
import com.braggbergoneoneone.dto.StockSectorConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StockSectorService extends GenericService<StockSector, Integer> {

	List<StockSector> findAll();

	ResultDTO addStockSector(StockSectorDTO stockSectorDTO, RequestDTO requestDTO);

	ResultDTO updateStockSector(StockSectorDTO stockSectorDTO, RequestDTO requestDTO);

    Page<StockSector> getAllStockSectors(Pageable pageable);

    Page<StockSector> getAllStockSectors(Specification<StockSector> spec, Pageable pageable);

	ResponseEntity<StockSectorPageDTO> getStockSectors(StockSectorSearchDTO stockSectorSearchDTO);
	
	List<StockSectorDTO> convertStockSectorsToStockSectorDTOs(List<StockSector> stockSectors, StockSectorConvertCriteriaDTO convertCriteria);

	StockSectorDTO getStockSectorDTOById(Integer stockSectorId);







}





