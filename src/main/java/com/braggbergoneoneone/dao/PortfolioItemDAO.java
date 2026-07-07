package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.PortfolioItem;





public interface PortfolioItemDAO extends GenericDAO<PortfolioItem, Integer> {
  
	List<PortfolioItem> findAll();
	






}


