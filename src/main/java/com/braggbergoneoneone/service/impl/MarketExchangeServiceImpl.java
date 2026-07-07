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
import com.braggbergoneoneone.dao.MarketExchangeDAO;
import com.braggbergoneoneone.domain.MarketExchange;
import com.braggbergoneoneone.dto.MarketExchangeDTO;
import com.braggbergoneoneone.dto.MarketExchangeSearchDTO;
import com.braggbergoneoneone.dto.MarketExchangePageDTO;
import com.braggbergoneoneone.dto.MarketExchangeConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.MarketExchangeService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class MarketExchangeServiceImpl extends GenericServiceImpl<MarketExchange, Integer> implements MarketExchangeService {

    private final static Logger logger = LoggerFactory.getLogger(MarketExchangeServiceImpl.class);

	@Autowired
	MarketExchangeDAO marketExchangeDao;

	


	@Override
	public GenericDAO<MarketExchange, Integer> getDAO() {
		return (GenericDAO<MarketExchange, Integer>) marketExchangeDao;
	}
	
	public List<MarketExchange> findAll () {
		List<MarketExchange> marketExchanges = marketExchangeDao.findAll();
		
		return marketExchanges;	
		
	}

	public ResultDTO addMarketExchange(MarketExchangeDTO marketExchangeDTO, RequestDTO requestDTO) {

		MarketExchange marketExchange = new MarketExchange();

		marketExchange.setMarketExchangeId(marketExchangeDTO.getMarketExchangeId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		marketExchange = marketExchangeDao.save(marketExchange);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<MarketExchange> getAllMarketExchanges(Pageable pageable) {
		return marketExchangeDao.findAll(pageable);
	}

	public Page<MarketExchange> getAllMarketExchanges(Specification<MarketExchange> spec, Pageable pageable) {
		return marketExchangeDao.findAll(spec, pageable);
	}

	public ResponseEntity<MarketExchangePageDTO> getMarketExchanges(MarketExchangeSearchDTO marketExchangeSearchDTO) {
	
			Integer marketExchangeId = marketExchangeSearchDTO.getMarketExchangeId(); 
 			String sortBy = marketExchangeSearchDTO.getSortBy();
			String sortOrder = marketExchangeSearchDTO.getSortOrder();
			String searchQuery = marketExchangeSearchDTO.getSearchQuery();
			Integer page = marketExchangeSearchDTO.getPage();
			Integer size = marketExchangeSearchDTO.getSize();

	        Specification<MarketExchange> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, marketExchangeId, "marketExchangeId"); 
			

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

		Page<MarketExchange> marketExchanges = this.getAllMarketExchanges(spec, pageable);
		
		//System.out.println(String.valueOf(marketExchanges.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(marketExchanges.getTotalPages()));
		
		List<MarketExchange> marketExchangesList = marketExchanges.getContent();
		
		MarketExchangeConvertCriteriaDTO convertCriteria = new MarketExchangeConvertCriteriaDTO();
		List<MarketExchangeDTO> marketExchangeDTOs = this.convertMarketExchangesToMarketExchangeDTOs(marketExchangesList,convertCriteria);
		
		MarketExchangePageDTO marketExchangePageDTO = new MarketExchangePageDTO();
		marketExchangePageDTO.setMarketExchanges(marketExchangeDTOs);
		marketExchangePageDTO.setTotalElements(marketExchanges.getTotalElements());
		return ResponseEntity.ok(marketExchangePageDTO);
	}

	public List<MarketExchangeDTO> convertMarketExchangesToMarketExchangeDTOs(List<MarketExchange> marketExchanges, MarketExchangeConvertCriteriaDTO convertCriteria) {
		
		List<MarketExchangeDTO> marketExchangeDTOs = new ArrayList<MarketExchangeDTO>();
		
		for (MarketExchange marketExchange : marketExchanges) {
			marketExchangeDTOs.add(convertMarketExchangeToMarketExchangeDTO(marketExchange,convertCriteria));
		}
		
		return marketExchangeDTOs;

	}
	
	public MarketExchangeDTO convertMarketExchangeToMarketExchangeDTO(MarketExchange marketExchange, MarketExchangeConvertCriteriaDTO convertCriteria) {
		
		MarketExchangeDTO marketExchangeDTO = new MarketExchangeDTO();
		
		marketExchangeDTO.setMarketExchangeId(marketExchange.getMarketExchangeId());

	

		
		return marketExchangeDTO;
	}

	public ResultDTO updateMarketExchange(MarketExchangeDTO marketExchangeDTO, RequestDTO requestDTO) {
		
		MarketExchange marketExchange = marketExchangeDao.getById(marketExchangeDTO.getMarketExchangeId());

		marketExchange.setMarketExchangeId(ControllerUtils.setValue(marketExchange.getMarketExchangeId(), marketExchangeDTO.getMarketExchangeId()));



        marketExchange = marketExchangeDao.save(marketExchange);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MarketExchangeDTO getMarketExchangeDTOById(Integer marketExchangeId) {
	
		MarketExchange marketExchange = marketExchangeDao.getById(marketExchangeId);
			
		
		MarketExchangeConvertCriteriaDTO convertCriteria = new MarketExchangeConvertCriteriaDTO();
		return(this.convertMarketExchangeToMarketExchangeDTO(marketExchange,convertCriteria));
	}







}
