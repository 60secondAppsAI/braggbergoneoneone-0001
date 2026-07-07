package com.braggbergoneoneone.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.service.impl.GenericServiceImpl;
import com.braggbergoneoneone.dao.StockIndicatorDAO;
import com.braggbergoneoneone.domain.StockIndicator;
import com.braggbergoneoneone.dto.StockIndicatorDTO;
import com.braggbergoneoneone.dto.StockIndicatorSearchDTO;
import com.braggbergoneoneone.dto.StockIndicatorPageDTO;
import com.braggbergoneoneone.dto.StockIndicatorConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.StockIndicatorService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class StockIndicatorServiceImpl extends GenericServiceImpl<StockIndicator, Integer> implements StockIndicatorService {

    private final static Logger logger = LoggerFactory.getLogger(StockIndicatorServiceImpl.class);

	@Autowired
	StockIndicatorDAO stockIndicatorDao;

	


	@Override
	public GenericDAO<StockIndicator, Integer> getDAO() {
		return (GenericDAO<StockIndicator, Integer>) stockIndicatorDao;
	}
	
	public List<StockIndicator> findAll () {
		List<StockIndicator> stockIndicators = stockIndicatorDao.findAll();
		
		return stockIndicators;	
		
	}

	public ResultDTO addStockIndicator(StockIndicatorDTO stockIndicatorDTO, RequestDTO requestDTO) {

		StockIndicator stockIndicator = new StockIndicator();

		stockIndicator.setStockIndicatorId(stockIndicatorDTO.getStockIndicatorId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		stockIndicator = stockIndicatorDao.save(stockIndicator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<StockIndicator> getAllStockIndicators(Pageable pageable) {
		return stockIndicatorDao.findAll(pageable);
	}

	public Page<StockIndicator> getAllStockIndicators(Specification<StockIndicator> spec, Pageable pageable) {
		return stockIndicatorDao.findAll(spec, pageable);
	}

	public ResponseEntity<StockIndicatorPageDTO> getStockIndicators(StockIndicatorSearchDTO stockIndicatorSearchDTO) {
	
			Integer stockIndicatorId = stockIndicatorSearchDTO.getStockIndicatorId(); 
 			String sortBy = stockIndicatorSearchDTO.getSortBy();
			String sortOrder = stockIndicatorSearchDTO.getSortOrder();
			String searchQuery = stockIndicatorSearchDTO.getSearchQuery();
			Integer page = stockIndicatorSearchDTO.getPage();
			Integer size = stockIndicatorSearchDTO.getSize();

	        Specification<StockIndicator> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, stockIndicatorId, "stockIndicatorId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<StockIndicator> stockIndicators = this.getAllStockIndicators(spec, pageable);
		
		//System.out.println(String.valueOf(stockIndicators.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(stockIndicators.getTotalPages()));
		
		List<StockIndicator> stockIndicatorsList = stockIndicators.getContent();
		
		StockIndicatorConvertCriteriaDTO convertCriteria = new StockIndicatorConvertCriteriaDTO();
		List<StockIndicatorDTO> stockIndicatorDTOs = this.convertStockIndicatorsToStockIndicatorDTOs(stockIndicatorsList,convertCriteria);
		
		StockIndicatorPageDTO stockIndicatorPageDTO = new StockIndicatorPageDTO();
		stockIndicatorPageDTO.setStockIndicators(stockIndicatorDTOs);
		stockIndicatorPageDTO.setTotalElements(stockIndicators.getTotalElements());
		return ResponseEntity.ok(stockIndicatorPageDTO);
	}

	public List<StockIndicatorDTO> convertStockIndicatorsToStockIndicatorDTOs(List<StockIndicator> stockIndicators, StockIndicatorConvertCriteriaDTO convertCriteria) {
		
		List<StockIndicatorDTO> stockIndicatorDTOs = new ArrayList<StockIndicatorDTO>();
		
		for (StockIndicator stockIndicator : stockIndicators) {
			stockIndicatorDTOs.add(convertStockIndicatorToStockIndicatorDTO(stockIndicator,convertCriteria));
		}
		
		return stockIndicatorDTOs;

	}
	
	public StockIndicatorDTO convertStockIndicatorToStockIndicatorDTO(StockIndicator stockIndicator, StockIndicatorConvertCriteriaDTO convertCriteria) {
		
		StockIndicatorDTO stockIndicatorDTO = new StockIndicatorDTO();
		
		stockIndicatorDTO.setStockIndicatorId(stockIndicator.getStockIndicatorId());

	

		
		return stockIndicatorDTO;
	}

	public ResultDTO updateStockIndicator(StockIndicatorDTO stockIndicatorDTO, RequestDTO requestDTO) {
		
		StockIndicator stockIndicator = stockIndicatorDao.getById(stockIndicatorDTO.getStockIndicatorId());

		stockIndicator.setStockIndicatorId(ControllerUtils.setValue(stockIndicator.getStockIndicatorId(), stockIndicatorDTO.getStockIndicatorId()));



        stockIndicator = stockIndicatorDao.save(stockIndicator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public StockIndicatorDTO getStockIndicatorDTOById(Integer stockIndicatorId) {
	
		StockIndicator stockIndicator = stockIndicatorDao.getById(stockIndicatorId);
			
		
		StockIndicatorConvertCriteriaDTO convertCriteria = new StockIndicatorConvertCriteriaDTO();
		return(this.convertStockIndicatorToStockIndicatorDTO(stockIndicator,convertCriteria));
	}







}
