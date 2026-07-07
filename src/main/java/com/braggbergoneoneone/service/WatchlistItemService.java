package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.WatchlistItem;
import com.braggbergoneoneone.dto.WatchlistItemDTO;
import com.braggbergoneoneone.dto.WatchlistItemSearchDTO;
import com.braggbergoneoneone.dto.WatchlistItemPageDTO;
import com.braggbergoneoneone.dto.WatchlistItemConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WatchlistItemService extends GenericService<WatchlistItem, Integer> {

	List<WatchlistItem> findAll();

	ResultDTO addWatchlistItem(WatchlistItemDTO watchlistItemDTO, RequestDTO requestDTO);

	ResultDTO updateWatchlistItem(WatchlistItemDTO watchlistItemDTO, RequestDTO requestDTO);

    Page<WatchlistItem> getAllWatchlistItems(Pageable pageable);

    Page<WatchlistItem> getAllWatchlistItems(Specification<WatchlistItem> spec, Pageable pageable);

	ResponseEntity<WatchlistItemPageDTO> getWatchlistItems(WatchlistItemSearchDTO watchlistItemSearchDTO);
	
	List<WatchlistItemDTO> convertWatchlistItemsToWatchlistItemDTOs(List<WatchlistItem> watchlistItems, WatchlistItemConvertCriteriaDTO convertCriteria);

	WatchlistItemDTO getWatchlistItemDTOById(Integer watchlistItemId);







}





