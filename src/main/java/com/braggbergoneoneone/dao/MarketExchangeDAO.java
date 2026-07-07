package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.MarketExchange;





public interface MarketExchangeDAO extends GenericDAO<MarketExchange, Integer> {
  
	List<MarketExchange> findAll();
	






}


