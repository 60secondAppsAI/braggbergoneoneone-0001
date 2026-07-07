package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.ArticleComment;





public interface ArticleCommentDAO extends GenericDAO<ArticleComment, Integer> {
  
	List<ArticleComment> findAll();
	






}


