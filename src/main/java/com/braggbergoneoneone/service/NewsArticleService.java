package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.NewsArticle;
import com.braggbergoneoneone.dto.NewsArticleDTO;
import com.braggbergoneoneone.dto.NewsArticleSearchDTO;
import com.braggbergoneoneone.dto.NewsArticlePageDTO;
import com.braggbergoneoneone.dto.NewsArticleConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface NewsArticleService extends GenericService<NewsArticle, Integer> {

	List<NewsArticle> findAll();

	ResultDTO addNewsArticle(NewsArticleDTO newsArticleDTO, RequestDTO requestDTO);

	ResultDTO updateNewsArticle(NewsArticleDTO newsArticleDTO, RequestDTO requestDTO);

    Page<NewsArticle> getAllNewsArticles(Pageable pageable);

    Page<NewsArticle> getAllNewsArticles(Specification<NewsArticle> spec, Pageable pageable);

	ResponseEntity<NewsArticlePageDTO> getNewsArticles(NewsArticleSearchDTO newsArticleSearchDTO);
	
	List<NewsArticleDTO> convertNewsArticlesToNewsArticleDTOs(List<NewsArticle> newsArticles, NewsArticleConvertCriteriaDTO convertCriteria);

	NewsArticleDTO getNewsArticleDTOById(Integer newsArticleId);







}





