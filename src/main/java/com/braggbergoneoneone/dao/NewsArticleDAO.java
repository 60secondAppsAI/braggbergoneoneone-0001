package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.NewsArticle;





public interface NewsArticleDAO extends GenericDAO<NewsArticle, Integer> {
  
	List<NewsArticle> findAll();
	






}


