package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.EconomicIndicator;





public interface EconomicIndicatorDAO extends GenericDAO<EconomicIndicator, Integer> {
  
	List<EconomicIndicator> findAll();
	






}


