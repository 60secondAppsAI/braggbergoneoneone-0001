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
import com.braggbergoneoneone.dao.PortfolioItemDAO;
import com.braggbergoneoneone.domain.PortfolioItem;
import com.braggbergoneoneone.dto.PortfolioItemDTO;
import com.braggbergoneoneone.dto.PortfolioItemSearchDTO;
import com.braggbergoneoneone.dto.PortfolioItemPageDTO;
import com.braggbergoneoneone.dto.PortfolioItemConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.PortfolioItemService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class PortfolioItemServiceImpl extends GenericServiceImpl<PortfolioItem, Integer> implements PortfolioItemService {

    private final static Logger logger = LoggerFactory.getLogger(PortfolioItemServiceImpl.class);

	@Autowired
	PortfolioItemDAO portfolioItemDao;

	


	@Override
	public GenericDAO<PortfolioItem, Integer> getDAO() {
		return (GenericDAO<PortfolioItem, Integer>) portfolioItemDao;
	}
	
	public List<PortfolioItem> findAll () {
		List<PortfolioItem> portfolioItems = portfolioItemDao.findAll();
		
		return portfolioItems;	
		
	}

	public ResultDTO addPortfolioItem(PortfolioItemDTO portfolioItemDTO, RequestDTO requestDTO) {

		PortfolioItem portfolioItem = new PortfolioItem();

		portfolioItem.setPortfolioItemId(portfolioItemDTO.getPortfolioItemId());


		portfolioItem.setQuantity(portfolioItemDTO.getQuantity());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		portfolioItem = portfolioItemDao.save(portfolioItem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PortfolioItem> getAllPortfolioItems(Pageable pageable) {
		return portfolioItemDao.findAll(pageable);
	}

	public Page<PortfolioItem> getAllPortfolioItems(Specification<PortfolioItem> spec, Pageable pageable) {
		return portfolioItemDao.findAll(spec, pageable);
	}

	public ResponseEntity<PortfolioItemPageDTO> getPortfolioItems(PortfolioItemSearchDTO portfolioItemSearchDTO) {
	
			Integer portfolioItemId = portfolioItemSearchDTO.getPortfolioItemId(); 
  			String sortBy = portfolioItemSearchDTO.getSortBy();
			String sortOrder = portfolioItemSearchDTO.getSortOrder();
			String searchQuery = portfolioItemSearchDTO.getSearchQuery();
			Integer page = portfolioItemSearchDTO.getPage();
			Integer size = portfolioItemSearchDTO.getSize();

	        Specification<PortfolioItem> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, portfolioItemId, "portfolioItemId"); 
			
			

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

		Page<PortfolioItem> portfolioItems = this.getAllPortfolioItems(spec, pageable);
		
		//System.out.println(String.valueOf(portfolioItems.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(portfolioItems.getTotalPages()));
		
		List<PortfolioItem> portfolioItemsList = portfolioItems.getContent();
		
		PortfolioItemConvertCriteriaDTO convertCriteria = new PortfolioItemConvertCriteriaDTO();
		List<PortfolioItemDTO> portfolioItemDTOs = this.convertPortfolioItemsToPortfolioItemDTOs(portfolioItemsList,convertCriteria);
		
		PortfolioItemPageDTO portfolioItemPageDTO = new PortfolioItemPageDTO();
		portfolioItemPageDTO.setPortfolioItems(portfolioItemDTOs);
		portfolioItemPageDTO.setTotalElements(portfolioItems.getTotalElements());
		return ResponseEntity.ok(portfolioItemPageDTO);
	}

	public List<PortfolioItemDTO> convertPortfolioItemsToPortfolioItemDTOs(List<PortfolioItem> portfolioItems, PortfolioItemConvertCriteriaDTO convertCriteria) {
		
		List<PortfolioItemDTO> portfolioItemDTOs = new ArrayList<PortfolioItemDTO>();
		
		for (PortfolioItem portfolioItem : portfolioItems) {
			portfolioItemDTOs.add(convertPortfolioItemToPortfolioItemDTO(portfolioItem,convertCriteria));
		}
		
		return portfolioItemDTOs;

	}
	
	public PortfolioItemDTO convertPortfolioItemToPortfolioItemDTO(PortfolioItem portfolioItem, PortfolioItemConvertCriteriaDTO convertCriteria) {
		
		PortfolioItemDTO portfolioItemDTO = new PortfolioItemDTO();
		
		portfolioItemDTO.setPortfolioItemId(portfolioItem.getPortfolioItemId());

	
		portfolioItemDTO.setQuantity(portfolioItem.getQuantity());

	

		
		return portfolioItemDTO;
	}

	public ResultDTO updatePortfolioItem(PortfolioItemDTO portfolioItemDTO, RequestDTO requestDTO) {
		
		PortfolioItem portfolioItem = portfolioItemDao.getById(portfolioItemDTO.getPortfolioItemId());

		portfolioItem.setPortfolioItemId(ControllerUtils.setValue(portfolioItem.getPortfolioItemId(), portfolioItemDTO.getPortfolioItemId()));

		portfolioItem.setQuantity(ControllerUtils.setValue(portfolioItem.getQuantity(), portfolioItemDTO.getQuantity()));



        portfolioItem = portfolioItemDao.save(portfolioItem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PortfolioItemDTO getPortfolioItemDTOById(Integer portfolioItemId) {
	
		PortfolioItem portfolioItem = portfolioItemDao.getById(portfolioItemId);
			
		
		PortfolioItemConvertCriteriaDTO convertCriteria = new PortfolioItemConvertCriteriaDTO();
		return(this.convertPortfolioItemToPortfolioItemDTO(portfolioItem,convertCriteria));
	}







}
