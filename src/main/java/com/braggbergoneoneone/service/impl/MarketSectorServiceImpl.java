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
import com.braggbergoneoneone.dao.MarketSectorDAO;
import com.braggbergoneoneone.domain.MarketSector;
import com.braggbergoneoneone.dto.MarketSectorDTO;
import com.braggbergoneoneone.dto.MarketSectorSearchDTO;
import com.braggbergoneoneone.dto.MarketSectorPageDTO;
import com.braggbergoneoneone.dto.MarketSectorConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.MarketSectorService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class MarketSectorServiceImpl extends GenericServiceImpl<MarketSector, Integer> implements MarketSectorService {

    private final static Logger logger = LoggerFactory.getLogger(MarketSectorServiceImpl.class);

	@Autowired
	MarketSectorDAO marketSectorDao;

	


	@Override
	public GenericDAO<MarketSector, Integer> getDAO() {
		return (GenericDAO<MarketSector, Integer>) marketSectorDao;
	}
	
	public List<MarketSector> findAll () {
		List<MarketSector> marketSectors = marketSectorDao.findAll();
		
		return marketSectors;	
		
	}

	public ResultDTO addMarketSector(MarketSectorDTO marketSectorDTO, RequestDTO requestDTO) {

		MarketSector marketSector = new MarketSector();

		marketSector.setMarketSectorId(marketSectorDTO.getMarketSectorId());


		marketSector.setName(marketSectorDTO.getName());


		marketSector.setDescription(marketSectorDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		marketSector = marketSectorDao.save(marketSector);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<MarketSector> getAllMarketSectors(Pageable pageable) {
		return marketSectorDao.findAll(pageable);
	}

	public Page<MarketSector> getAllMarketSectors(Specification<MarketSector> spec, Pageable pageable) {
		return marketSectorDao.findAll(spec, pageable);
	}

	public ResponseEntity<MarketSectorPageDTO> getMarketSectors(MarketSectorSearchDTO marketSectorSearchDTO) {
	
			Integer marketSectorId = marketSectorSearchDTO.getMarketSectorId(); 
 			String name = marketSectorSearchDTO.getName(); 
 			String description = marketSectorSearchDTO.getDescription(); 
 			String sortBy = marketSectorSearchDTO.getSortBy();
			String sortOrder = marketSectorSearchDTO.getSortOrder();
			String searchQuery = marketSectorSearchDTO.getSearchQuery();
			Integer page = marketSectorSearchDTO.getPage();
			Integer size = marketSectorSearchDTO.getSize();

	        Specification<MarketSector> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, marketSectorId, "marketSectorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<MarketSector> marketSectors = this.getAllMarketSectors(spec, pageable);
		
		//System.out.println(String.valueOf(marketSectors.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(marketSectors.getTotalPages()));
		
		List<MarketSector> marketSectorsList = marketSectors.getContent();
		
		MarketSectorConvertCriteriaDTO convertCriteria = new MarketSectorConvertCriteriaDTO();
		List<MarketSectorDTO> marketSectorDTOs = this.convertMarketSectorsToMarketSectorDTOs(marketSectorsList,convertCriteria);
		
		MarketSectorPageDTO marketSectorPageDTO = new MarketSectorPageDTO();
		marketSectorPageDTO.setMarketSectors(marketSectorDTOs);
		marketSectorPageDTO.setTotalElements(marketSectors.getTotalElements());
		return ResponseEntity.ok(marketSectorPageDTO);
	}

	public List<MarketSectorDTO> convertMarketSectorsToMarketSectorDTOs(List<MarketSector> marketSectors, MarketSectorConvertCriteriaDTO convertCriteria) {
		
		List<MarketSectorDTO> marketSectorDTOs = new ArrayList<MarketSectorDTO>();
		
		for (MarketSector marketSector : marketSectors) {
			marketSectorDTOs.add(convertMarketSectorToMarketSectorDTO(marketSector,convertCriteria));
		}
		
		return marketSectorDTOs;

	}
	
	public MarketSectorDTO convertMarketSectorToMarketSectorDTO(MarketSector marketSector, MarketSectorConvertCriteriaDTO convertCriteria) {
		
		MarketSectorDTO marketSectorDTO = new MarketSectorDTO();
		
		marketSectorDTO.setMarketSectorId(marketSector.getMarketSectorId());

	
		marketSectorDTO.setName(marketSector.getName());

	
		marketSectorDTO.setDescription(marketSector.getDescription());

	

		
		return marketSectorDTO;
	}

	public ResultDTO updateMarketSector(MarketSectorDTO marketSectorDTO, RequestDTO requestDTO) {
		
		MarketSector marketSector = marketSectorDao.getById(marketSectorDTO.getMarketSectorId());

		marketSector.setMarketSectorId(ControllerUtils.setValue(marketSector.getMarketSectorId(), marketSectorDTO.getMarketSectorId()));

		marketSector.setName(ControllerUtils.setValue(marketSector.getName(), marketSectorDTO.getName()));

		marketSector.setDescription(ControllerUtils.setValue(marketSector.getDescription(), marketSectorDTO.getDescription()));



        marketSector = marketSectorDao.save(marketSector);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MarketSectorDTO getMarketSectorDTOById(Integer marketSectorId) {
	
		MarketSector marketSector = marketSectorDao.getById(marketSectorId);
			
		
		MarketSectorConvertCriteriaDTO convertCriteria = new MarketSectorConvertCriteriaDTO();
		return(this.convertMarketSectorToMarketSectorDTO(marketSector,convertCriteria));
	}







}
