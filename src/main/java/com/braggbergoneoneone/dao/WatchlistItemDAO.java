package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.WatchlistItem;





public interface WatchlistItemDAO extends GenericDAO<WatchlistItem, Integer> {
  
	List<WatchlistItem> findAll();
	






}


