package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.StockIndicator;





public interface StockIndicatorDAO extends GenericDAO<StockIndicator, Integer> {
  
	List<StockIndicator> findAll();
	






}


