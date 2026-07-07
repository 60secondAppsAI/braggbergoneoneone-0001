package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.Stock;
import com.braggbergoneoneone.dto.StockDTO;
import com.braggbergoneoneone.dto.StockSearchDTO;
import com.braggbergoneoneone.dto.StockPageDTO;
import com.braggbergoneoneone.dto.StockConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StockService extends GenericService<Stock, Integer> {

	List<Stock> findAll();

	ResultDTO addStock(StockDTO stockDTO, RequestDTO requestDTO);

	ResultDTO updateStock(StockDTO stockDTO, RequestDTO requestDTO);

    Page<Stock> getAllStocks(Pageable pageable);

    Page<Stock> getAllStocks(Specification<Stock> spec, Pageable pageable);

	ResponseEntity<StockPageDTO> getStocks(StockSearchDTO stockSearchDTO);
	
	List<StockDTO> convertStocksToStockDTOs(List<Stock> stocks, StockConvertCriteriaDTO convertCriteria);

	StockDTO getStockDTOById(Integer stockId);







}





