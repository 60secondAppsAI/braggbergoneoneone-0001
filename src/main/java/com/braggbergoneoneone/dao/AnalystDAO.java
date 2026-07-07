package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Analyst;





public interface AnalystDAO extends GenericDAO<Analyst, Integer> {
  
	List<Analyst> findAll();
	






}


