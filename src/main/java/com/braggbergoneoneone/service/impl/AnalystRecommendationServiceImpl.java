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
import com.braggbergoneoneone.dao.AnalystRecommendationDAO;
import com.braggbergoneoneone.domain.AnalystRecommendation;
import com.braggbergoneoneone.dto.AnalystRecommendationDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationSearchDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationPageDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.AnalystRecommendationService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class AnalystRecommendationServiceImpl extends GenericServiceImpl<AnalystRecommendation, Integer> implements AnalystRecommendationService {

    private final static Logger logger = LoggerFactory.getLogger(AnalystRecommendationServiceImpl.class);

	@Autowired
	AnalystRecommendationDAO analystRecommendationDao;

	


	@Override
	public GenericDAO<AnalystRecommendation, Integer> getDAO() {
		return (GenericDAO<AnalystRecommendation, Integer>) analystRecommendationDao;
	}
	
	public List<AnalystRecommendation> findAll () {
		List<AnalystRecommendation> analystRecommendations = analystRecommendationDao.findAll();
		
		return analystRecommendations;	
		
	}

	public ResultDTO addAnalystRecommendation(AnalystRecommendationDTO analystRecommendationDTO, RequestDTO requestDTO) {

		AnalystRecommendation analystRecommendation = new AnalystRecommendation();

		analystRecommendation.setAnalystRecommendationId(analystRecommendationDTO.getAnalystRecommendationId());


		analystRecommendation.setRecommendation(analystRecommendationDTO.getRecommendation());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		analystRecommendation = analystRecommendationDao.save(analystRecommendation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AnalystRecommendation> getAllAnalystRecommendations(Pageable pageable) {
		return analystRecommendationDao.findAll(pageable);
	}

	public Page<AnalystRecommendation> getAllAnalystRecommendations(Specification<AnalystRecommendation> spec, Pageable pageable) {
		return analystRecommendationDao.findAll(spec, pageable);
	}

	public ResponseEntity<AnalystRecommendationPageDTO> getAnalystRecommendations(AnalystRecommendationSearchDTO analystRecommendationSearchDTO) {
	
			Integer analystRecommendationId = analystRecommendationSearchDTO.getAnalystRecommendationId(); 
 			String recommendation = analystRecommendationSearchDTO.getRecommendation(); 
 			String sortBy = analystRecommendationSearchDTO.getSortBy();
			String sortOrder = analystRecommendationSearchDTO.getSortOrder();
			String searchQuery = analystRecommendationSearchDTO.getSearchQuery();
			Integer page = analystRecommendationSearchDTO.getPage();
			Integer size = analystRecommendationSearchDTO.getSize();

	        Specification<AnalystRecommendation> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, analystRecommendationId, "analystRecommendationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, recommendation, "recommendation"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("recommendation")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AnalystRecommendation> analystRecommendations = this.getAllAnalystRecommendations(spec, pageable);
		
		//System.out.println(String.valueOf(analystRecommendations.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(analystRecommendations.getTotalPages()));
		
		List<AnalystRecommendation> analystRecommendationsList = analystRecommendations.getContent();
		
		AnalystRecommendationConvertCriteriaDTO convertCriteria = new AnalystRecommendationConvertCriteriaDTO();
		List<AnalystRecommendationDTO> analystRecommendationDTOs = this.convertAnalystRecommendationsToAnalystRecommendationDTOs(analystRecommendationsList,convertCriteria);
		
		AnalystRecommendationPageDTO analystRecommendationPageDTO = new AnalystRecommendationPageDTO();
		analystRecommendationPageDTO.setAnalystRecommendations(analystRecommendationDTOs);
		analystRecommendationPageDTO.setTotalElements(analystRecommendations.getTotalElements());
		return ResponseEntity.ok(analystRecommendationPageDTO);
	}

	public List<AnalystRecommendationDTO> convertAnalystRecommendationsToAnalystRecommendationDTOs(List<AnalystRecommendation> analystRecommendations, AnalystRecommendationConvertCriteriaDTO convertCriteria) {
		
		List<AnalystRecommendationDTO> analystRecommendationDTOs = new ArrayList<AnalystRecommendationDTO>();
		
		for (AnalystRecommendation analystRecommendation : analystRecommendations) {
			analystRecommendationDTOs.add(convertAnalystRecommendationToAnalystRecommendationDTO(analystRecommendation,convertCriteria));
		}
		
		return analystRecommendationDTOs;

	}
	
	public AnalystRecommendationDTO convertAnalystRecommendationToAnalystRecommendationDTO(AnalystRecommendation analystRecommendation, AnalystRecommendationConvertCriteriaDTO convertCriteria) {
		
		AnalystRecommendationDTO analystRecommendationDTO = new AnalystRecommendationDTO();
		
		analystRecommendationDTO.setAnalystRecommendationId(analystRecommendation.getAnalystRecommendationId());

	
		analystRecommendationDTO.setRecommendation(analystRecommendation.getRecommendation());

	

		
		return analystRecommendationDTO;
	}

	public ResultDTO updateAnalystRecommendation(AnalystRecommendationDTO analystRecommendationDTO, RequestDTO requestDTO) {
		
		AnalystRecommendation analystRecommendation = analystRecommendationDao.getById(analystRecommendationDTO.getAnalystRecommendationId());

		analystRecommendation.setAnalystRecommendationId(ControllerUtils.setValue(analystRecommendation.getAnalystRecommendationId(), analystRecommendationDTO.getAnalystRecommendationId()));

		analystRecommendation.setRecommendation(ControllerUtils.setValue(analystRecommendation.getRecommendation(), analystRecommendationDTO.getRecommendation()));



        analystRecommendation = analystRecommendationDao.save(analystRecommendation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AnalystRecommendationDTO getAnalystRecommendationDTOById(Integer analystRecommendationId) {
	
		AnalystRecommendation analystRecommendation = analystRecommendationDao.getById(analystRecommendationId);
			
		
		AnalystRecommendationConvertCriteriaDTO convertCriteria = new AnalystRecommendationConvertCriteriaDTO();
		return(this.convertAnalystRecommendationToAnalystRecommendationDTO(analystRecommendation,convertCriteria));
	}







}
