package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Trader;





public interface TraderDAO extends GenericDAO<Trader, Integer> {
  
	List<Trader> findAll();
	






}


