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
import com.braggbergoneoneone.dao.AnalystDAO;
import com.braggbergoneoneone.domain.Analyst;
import com.braggbergoneoneone.dto.AnalystDTO;
import com.braggbergoneoneone.dto.AnalystSearchDTO;
import com.braggbergoneoneone.dto.AnalystPageDTO;
import com.braggbergoneoneone.dto.AnalystConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.AnalystService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class AnalystServiceImpl extends GenericServiceImpl<Analyst, Integer> implements AnalystService {

    private final static Logger logger = LoggerFactory.getLogger(AnalystServiceImpl.class);

	@Autowired
	AnalystDAO analystDao;

	


	@Override
	public GenericDAO<Analyst, Integer> getDAO() {
		return (GenericDAO<Analyst, Integer>) analystDao;
	}
	
	public List<Analyst> findAll () {
		List<Analyst> analysts = analystDao.findAll();
		
		return analysts;	
		
	}

	public ResultDTO addAnalyst(AnalystDTO analystDTO, RequestDTO requestDTO) {

		Analyst analyst = new Analyst();

		analyst.setAnalystId(analystDTO.getAnalystId());


		analyst.setName(analystDTO.getName());


		analyst.setFirm(analystDTO.getFirm());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		analyst = analystDao.save(analyst);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Analyst> getAllAnalysts(Pageable pageable) {
		return analystDao.findAll(pageable);
	}

	public Page<Analyst> getAllAnalysts(Specification<Analyst> spec, Pageable pageable) {
		return analystDao.findAll(spec, pageable);
	}

	public ResponseEntity<AnalystPageDTO> getAnalysts(AnalystSearchDTO analystSearchDTO) {
	
			Integer analystId = analystSearchDTO.getAnalystId(); 
 			String name = analystSearchDTO.getName(); 
 			String firm = analystSearchDTO.getFirm(); 
 			String sortBy = analystSearchDTO.getSortBy();
			String sortOrder = analystSearchDTO.getSortOrder();
			String searchQuery = analystSearchDTO.getSearchQuery();
			Integer page = analystSearchDTO.getPage();
			Integer size = analystSearchDTO.getSize();

	        Specification<Analyst> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, analystId, "analystId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, firm, "firm"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("firm")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Analyst> analysts = this.getAllAnalysts(spec, pageable);
		
		//System.out.println(String.valueOf(analysts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(analysts.getTotalPages()));
		
		List<Analyst> analystsList = analysts.getContent();
		
		AnalystConvertCriteriaDTO convertCriteria = new AnalystConvertCriteriaDTO();
		List<AnalystDTO> analystDTOs = this.convertAnalystsToAnalystDTOs(analystsList,convertCriteria);
		
		AnalystPageDTO analystPageDTO = new AnalystPageDTO();
		analystPageDTO.setAnalysts(analystDTOs);
		analystPageDTO.setTotalElements(analysts.getTotalElements());
		return ResponseEntity.ok(analystPageDTO);
	}

	public List<AnalystDTO> convertAnalystsToAnalystDTOs(List<Analyst> analysts, AnalystConvertCriteriaDTO convertCriteria) {
		
		List<AnalystDTO> analystDTOs = new ArrayList<AnalystDTO>();
		
		for (Analyst analyst : analysts) {
			analystDTOs.add(convertAnalystToAnalystDTO(analyst,convertCriteria));
		}
		
		return analystDTOs;

	}
	
	public AnalystDTO convertAnalystToAnalystDTO(Analyst analyst, AnalystConvertCriteriaDTO convertCriteria) {
		
		AnalystDTO analystDTO = new AnalystDTO();
		
		analystDTO.setAnalystId(analyst.getAnalystId());

	
		analystDTO.setName(analyst.getName());

	
		analystDTO.setFirm(analyst.getFirm());

	

		
		return analystDTO;
	}

	public ResultDTO updateAnalyst(AnalystDTO analystDTO, RequestDTO requestDTO) {
		
		Analyst analyst = analystDao.getById(analystDTO.getAnalystId());

		analyst.setAnalystId(ControllerUtils.setValue(analyst.getAnalystId(), analystDTO.getAnalystId()));

		analyst.setName(ControllerUtils.setValue(analyst.getName(), analystDTO.getName()));

		analyst.setFirm(ControllerUtils.setValue(analyst.getFirm(), analystDTO.getFirm()));



        analyst = analystDao.save(analyst);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AnalystDTO getAnalystDTOById(Integer analystId) {
	
		Analyst analyst = analystDao.getById(analystId);
			
		
		AnalystConvertCriteriaDTO convertCriteria = new AnalystConvertCriteriaDTO();
		return(this.convertAnalystToAnalystDTO(analyst,convertCriteria));
	}







}
