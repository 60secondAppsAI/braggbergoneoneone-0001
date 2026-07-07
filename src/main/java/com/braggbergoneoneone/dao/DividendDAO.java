package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Dividend;





public interface DividendDAO extends GenericDAO<Dividend, Integer> {
  
	List<Dividend> findAll();
	






}


