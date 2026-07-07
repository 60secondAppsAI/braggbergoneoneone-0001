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
import com.braggbergoneoneone.dao.StockSectorDAO;
import com.braggbergoneoneone.domain.StockSector;
import com.braggbergoneoneone.dto.StockSectorDTO;
import com.braggbergoneoneone.dto.StockSectorSearchDTO;
import com.braggbergoneoneone.dto.StockSectorPageDTO;
import com.braggbergoneoneone.dto.StockSectorConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.StockSectorService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class StockSectorServiceImpl extends GenericServiceImpl<StockSector, Integer> implements StockSectorService {

    private final static Logger logger = LoggerFactory.getLogger(StockSectorServiceImpl.class);

	@Autowired
	StockSectorDAO stockSectorDao;

	


	@Override
	public GenericDAO<StockSector, Integer> getDAO() {
		return (GenericDAO<StockSector, Integer>) stockSectorDao;
	}
	
	public List<StockSector> findAll () {
		List<StockSector> stockSectors = stockSectorDao.findAll();
		
		return stockSectors;	
		
	}

	public ResultDTO addStockSector(StockSectorDTO stockSectorDTO, RequestDTO requestDTO) {

		StockSector stockSector = new StockSector();

		stockSector.setStockSectorId(stockSectorDTO.getStockSectorId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		stockSector = stockSectorDao.save(stockSector);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<StockSector> getAllStockSectors(Pageable pageable) {
		return stockSectorDao.findAll(pageable);
	}

	public Page<StockSector> getAllStockSectors(Specification<StockSector> spec, Pageable pageable) {
		return stockSectorDao.findAll(spec, pageable);
	}

	public ResponseEntity<StockSectorPageDTO> getStockSectors(StockSectorSearchDTO stockSectorSearchDTO) {
	
			Integer stockSectorId = stockSectorSearchDTO.getStockSectorId(); 
 			String sortBy = stockSectorSearchDTO.getSortBy();
			String sortOrder = stockSectorSearchDTO.getSortOrder();
			String searchQuery = stockSectorSearchDTO.getSearchQuery();
			Integer page = stockSectorSearchDTO.getPage();
			Integer size = stockSectorSearchDTO.getSize();

	        Specification<StockSector> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, stockSectorId, "stockSectorId"); 
			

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

		Page<StockSector> stockSectors = this.getAllStockSectors(spec, pageable);
		
		//System.out.println(String.valueOf(stockSectors.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(stockSectors.getTotalPages()));
		
		List<StockSector> stockSectorsList = stockSectors.getContent();
		
		StockSectorConvertCriteriaDTO convertCriteria = new StockSectorConvertCriteriaDTO();
		List<StockSectorDTO> stockSectorDTOs = this.convertStockSectorsToStockSectorDTOs(stockSectorsList,convertCriteria);
		
		StockSectorPageDTO stockSectorPageDTO = new StockSectorPageDTO();
		stockSectorPageDTO.setStockSectors(stockSectorDTOs);
		stockSectorPageDTO.setTotalElements(stockSectors.getTotalElements());
		return ResponseEntity.ok(stockSectorPageDTO);
	}

	public List<StockSectorDTO> convertStockSectorsToStockSectorDTOs(List<StockSector> stockSectors, StockSectorConvertCriteriaDTO convertCriteria) {
		
		List<StockSectorDTO> stockSectorDTOs = new ArrayList<StockSectorDTO>();
		
		for (StockSector stockSector : stockSectors) {
			stockSectorDTOs.add(convertStockSectorToStockSectorDTO(stockSector,convertCriteria));
		}
		
		return stockSectorDTOs;

	}
	
	public StockSectorDTO convertStockSectorToStockSectorDTO(StockSector stockSector, StockSectorConvertCriteriaDTO convertCriteria) {
		
		StockSectorDTO stockSectorDTO = new StockSectorDTO();
		
		stockSectorDTO.setStockSectorId(stockSector.getStockSectorId());

	

		
		return stockSectorDTO;
	}

	public ResultDTO updateStockSector(StockSectorDTO stockSectorDTO, RequestDTO requestDTO) {
		
		StockSector stockSector = stockSectorDao.getById(stockSectorDTO.getStockSectorId());

		stockSector.setStockSectorId(ControllerUtils.setValue(stockSector.getStockSectorId(), stockSectorDTO.getStockSectorId()));



        stockSector = stockSectorDao.save(stockSector);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public StockSectorDTO getStockSectorDTOById(Integer stockSectorId) {
	
		StockSector stockSector = stockSectorDao.getById(stockSectorId);
			
		
		StockSectorConvertCriteriaDTO convertCriteria = new StockSectorConvertCriteriaDTO();
		return(this.convertStockSectorToStockSectorDTO(stockSector,convertCriteria));
	}







}
