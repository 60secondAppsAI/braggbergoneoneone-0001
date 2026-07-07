package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.PortfolioItem;
import com.braggbergoneoneone.dto.PortfolioItemDTO;
import com.braggbergoneoneone.dto.PortfolioItemSearchDTO;
import com.braggbergoneoneone.dto.PortfolioItemPageDTO;
import com.braggbergoneoneone.dto.PortfolioItemConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PortfolioItemService extends GenericService<PortfolioItem, Integer> {

	List<PortfolioItem> findAll();

	ResultDTO addPortfolioItem(PortfolioItemDTO portfolioItemDTO, RequestDTO requestDTO);

	ResultDTO updatePortfolioItem(PortfolioItemDTO portfolioItemDTO, RequestDTO requestDTO);

    Page<PortfolioItem> getAllPortfolioItems(Pageable pageable);

    Page<PortfolioItem> getAllPortfolioItems(Specification<PortfolioItem> spec, Pageable pageable);

	ResponseEntity<PortfolioItemPageDTO> getPortfolioItems(PortfolioItemSearchDTO portfolioItemSearchDTO);
	
	List<PortfolioItemDTO> convertPortfolioItemsToPortfolioItemDTOs(List<PortfolioItem> portfolioItems, PortfolioItemConvertCriteriaDTO convertCriteria);

	PortfolioItemDTO getPortfolioItemDTOById(Integer portfolioItemId);







}





