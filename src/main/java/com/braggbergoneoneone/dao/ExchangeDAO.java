package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Exchange;





public interface ExchangeDAO extends GenericDAO<Exchange, Integer> {
  
	List<Exchange> findAll();
	






}


