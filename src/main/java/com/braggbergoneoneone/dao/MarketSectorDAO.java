package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.MarketSector;





public interface MarketSectorDAO extends GenericDAO<MarketSector, Integer> {
  
	List<MarketSector> findAll();
	






}


