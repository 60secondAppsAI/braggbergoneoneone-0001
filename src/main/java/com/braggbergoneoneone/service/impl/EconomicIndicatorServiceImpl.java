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
import com.braggbergoneoneone.dao.EconomicIndicatorDAO;
import com.braggbergoneoneone.domain.EconomicIndicator;
import com.braggbergoneoneone.dto.EconomicIndicatorDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorSearchDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorPageDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.EconomicIndicatorService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class EconomicIndicatorServiceImpl extends GenericServiceImpl<EconomicIndicator, Integer> implements EconomicIndicatorService {

    private final static Logger logger = LoggerFactory.getLogger(EconomicIndicatorServiceImpl.class);

	@Autowired
	EconomicIndicatorDAO economicIndicatorDao;

	


	@Override
	public GenericDAO<EconomicIndicator, Integer> getDAO() {
		return (GenericDAO<EconomicIndicator, Integer>) economicIndicatorDao;
	}
	
	public List<EconomicIndicator> findAll () {
		List<EconomicIndicator> economicIndicators = economicIndicatorDao.findAll();
		
		return economicIndicators;	
		
	}

	public ResultDTO addEconomicIndicator(EconomicIndicatorDTO economicIndicatorDTO, RequestDTO requestDTO) {

		EconomicIndicator economicIndicator = new EconomicIndicator();

		economicIndicator.setEconomicIndicatorId(economicIndicatorDTO.getEconomicIndicatorId());


		economicIndicator.setName(economicIndicatorDTO.getName());


		economicIndicator.setValue(economicIndicatorDTO.getValue());


		economicIndicator.setDateReported(economicIndicatorDTO.getDateReported());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		economicIndicator = economicIndicatorDao.save(economicIndicator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<EconomicIndicator> getAllEconomicIndicators(Pageable pageable) {
		return economicIndicatorDao.findAll(pageable);
	}

	public Page<EconomicIndicator> getAllEconomicIndicators(Specification<EconomicIndicator> spec, Pageable pageable) {
		return economicIndicatorDao.findAll(spec, pageable);
	}

	public ResponseEntity<EconomicIndicatorPageDTO> getEconomicIndicators(EconomicIndicatorSearchDTO economicIndicatorSearchDTO) {
	
			Integer economicIndicatorId = economicIndicatorSearchDTO.getEconomicIndicatorId(); 
 			String name = economicIndicatorSearchDTO.getName(); 
    			String sortBy = economicIndicatorSearchDTO.getSortBy();
			String sortOrder = economicIndicatorSearchDTO.getSortOrder();
			String searchQuery = economicIndicatorSearchDTO.getSearchQuery();
			Integer page = economicIndicatorSearchDTO.getPage();
			Integer size = economicIndicatorSearchDTO.getSize();

	        Specification<EconomicIndicator> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, economicIndicatorId, "economicIndicatorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<EconomicIndicator> economicIndicators = this.getAllEconomicIndicators(spec, pageable);
		
		//System.out.println(String.valueOf(economicIndicators.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(economicIndicators.getTotalPages()));
		
		List<EconomicIndicator> economicIndicatorsList = economicIndicators.getContent();
		
		EconomicIndicatorConvertCriteriaDTO convertCriteria = new EconomicIndicatorConvertCriteriaDTO();
		List<EconomicIndicatorDTO> economicIndicatorDTOs = this.convertEconomicIndicatorsToEconomicIndicatorDTOs(economicIndicatorsList,convertCriteria);
		
		EconomicIndicatorPageDTO economicIndicatorPageDTO = new EconomicIndicatorPageDTO();
		economicIndicatorPageDTO.setEconomicIndicators(economicIndicatorDTOs);
		economicIndicatorPageDTO.setTotalElements(economicIndicators.getTotalElements());
		return ResponseEntity.ok(economicIndicatorPageDTO);
	}

	public List<EconomicIndicatorDTO> convertEconomicIndicatorsToEconomicIndicatorDTOs(List<EconomicIndicator> economicIndicators, EconomicIndicatorConvertCriteriaDTO convertCriteria) {
		
		List<EconomicIndicatorDTO> economicIndicatorDTOs = new ArrayList<EconomicIndicatorDTO>();
		
		for (EconomicIndicator economicIndicator : economicIndicators) {
			economicIndicatorDTOs.add(convertEconomicIndicatorToEconomicIndicatorDTO(economicIndicator,convertCriteria));
		}
		
		return economicIndicatorDTOs;

	}
	
	public EconomicIndicatorDTO convertEconomicIndicatorToEconomicIndicatorDTO(EconomicIndicator economicIndicator, EconomicIndicatorConvertCriteriaDTO convertCriteria) {
		
		EconomicIndicatorDTO economicIndicatorDTO = new EconomicIndicatorDTO();
		
		economicIndicatorDTO.setEconomicIndicatorId(economicIndicator.getEconomicIndicatorId());

	
		economicIndicatorDTO.setName(economicIndicator.getName());

	
		economicIndicatorDTO.setValue(economicIndicator.getValue());

	
		economicIndicatorDTO.setDateReported(economicIndicator.getDateReported());

	

		
		return economicIndicatorDTO;
	}

	public ResultDTO updateEconomicIndicator(EconomicIndicatorDTO economicIndicatorDTO, RequestDTO requestDTO) {
		
		EconomicIndicator economicIndicator = economicIndicatorDao.getById(economicIndicatorDTO.getEconomicIndicatorId());

		economicIndicator.setEconomicIndicatorId(ControllerUtils.setValue(economicIndicator.getEconomicIndicatorId(), economicIndicatorDTO.getEconomicIndicatorId()));

		economicIndicator.setName(ControllerUtils.setValue(economicIndicator.getName(), economicIndicatorDTO.getName()));

		economicIndicator.setValue(ControllerUtils.setValue(economicIndicator.getValue(), economicIndicatorDTO.getValue()));

		economicIndicator.setDateReported(ControllerUtils.setValue(economicIndicator.getDateReported(), economicIndicatorDTO.getDateReported()));



        economicIndicator = economicIndicatorDao.save(economicIndicator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EconomicIndicatorDTO getEconomicIndicatorDTOById(Integer economicIndicatorId) {
	
		EconomicIndicator economicIndicator = economicIndicatorDao.getById(economicIndicatorId);
			
		
		EconomicIndicatorConvertCriteriaDTO convertCriteria = new EconomicIndicatorConvertCriteriaDTO();
		return(this.convertEconomicIndicatorToEconomicIndicatorDTO(economicIndicator,convertCriteria));
	}







}
