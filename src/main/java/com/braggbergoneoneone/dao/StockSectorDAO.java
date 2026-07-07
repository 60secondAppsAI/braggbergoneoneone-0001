package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.StockSector;





public interface StockSectorDAO extends GenericDAO<StockSector, Integer> {
  
	List<StockSector> findAll();
	






}


