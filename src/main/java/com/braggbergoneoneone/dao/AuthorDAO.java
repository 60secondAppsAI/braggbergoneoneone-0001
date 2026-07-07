package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Author;





public interface AuthorDAO extends GenericDAO<Author, Integer> {
  
	List<Author> findAll();
	






}


