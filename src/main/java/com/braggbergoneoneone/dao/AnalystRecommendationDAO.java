package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.AnalystRecommendation;





public interface AnalystRecommendationDAO extends GenericDAO<AnalystRecommendation, Integer> {
  
	List<AnalystRecommendation> findAll();
	






}


