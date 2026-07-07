package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Market;





public interface MarketDAO extends GenericDAO<Market, Integer> {
  
	List<Market> findAll();
	






}


