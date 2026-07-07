package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Portfolio;





public interface PortfolioDAO extends GenericDAO<Portfolio, Integer> {
  
	List<Portfolio> findAll();
	






}


