package com.braggbergoneoneone.dao;

import java.util.List;

import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.domain.Transaction;





public interface TransactionDAO extends GenericDAO<Transaction, Integer> {
  
	List<Transaction> findAll();
	






}


