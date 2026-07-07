package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Stock;





public interface StockDAO extends GenericDAO<Stock, Integer> {
  
	List<Stock> findAll();
	






}


