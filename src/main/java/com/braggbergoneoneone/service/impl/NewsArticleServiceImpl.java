package com.braggbergoneoneone.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggbergoneoneone.dao.GenericDAO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.service.impl.GenericServiceImpl;
import com.braggbergoneoneone.dao.NewsArticleDAO;
import com.braggbergoneoneone.domain.NewsArticle;
import com.braggbergoneoneone.dto.NewsArticleDTO;
import com.braggbergoneoneone.dto.NewsArticleSearchDTO;
import com.braggbergoneoneone.dto.NewsArticlePageDTO;
import com.braggbergoneoneone.dto.NewsArticleConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.NewsArticleService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class NewsArticleServiceImpl extends GenericServiceImpl<NewsArticle, Integer> implements NewsArticleService {

    private final static Logger logger = LoggerFactory.getLogger(NewsArticleServiceImpl.class);

	@Autowired
	NewsArticleDAO newsArticleDao;

	


	@Override
	public GenericDAO<NewsArticle, Integer> getDAO() {
		return (GenericDAO<NewsArticle, Integer>) newsArticleDao;
	}
	
	public List<NewsArticle> findAll () {
		List<NewsArticle> newsArticles = newsArticleDao.findAll();
		
		return newsArticles;	
		
	}

	public ResultDTO addNewsArticle(NewsArticleDTO newsArticleDTO, RequestDTO requestDTO) {

		NewsArticle newsArticle = new NewsArticle();

		newsArticle.setNewsArticleId(newsArticleDTO.getNewsArticleId());


		newsArticle.setTitle(newsArticleDTO.getTitle());


		newsArticle.setContent(newsArticleDTO.getContent());


		newsArticle.setPublicationDate(newsArticleDTO.getPublicationDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		newsArticle = newsArticleDao.save(newsArticle);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<NewsArticle> getAllNewsArticles(Pageable pageable) {
		return newsArticleDao.findAll(pageable);
	}

	public Page<NewsArticle> getAllNewsArticles(Specification<NewsArticle> spec, Pageable pageable) {
		return newsArticleDao.findAll(spec, pageable);
	}

	public ResponseEntity<NewsArticlePageDTO> getNewsArticles(NewsArticleSearchDTO newsArticleSearchDTO) {
	
			Integer newsArticleId = newsArticleSearchDTO.getNewsArticleId(); 
 			String title = newsArticleSearchDTO.getTitle(); 
 			String content = newsArticleSearchDTO.getContent(); 
   			String sortBy = newsArticleSearchDTO.getSortBy();
			String sortOrder = newsArticleSearchDTO.getSortOrder();
			String searchQuery = newsArticleSearchDTO.getSearchQuery();
			Integer page = newsArticleSearchDTO.getPage();
			Integer size = newsArticleSearchDTO.getSize();

	        Specification<NewsArticle> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, newsArticleId, "newsArticleId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, content, "content"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("content")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<NewsArticle> newsArticles = this.getAllNewsArticles(spec, pageable);
		
		//System.out.println(String.valueOf(newsArticles.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(newsArticles.getTotalPages()));
		
		List<NewsArticle> newsArticlesList = newsArticles.getContent();
		
		NewsArticleConvertCriteriaDTO convertCriteria = new NewsArticleConvertCriteriaDTO();
		List<NewsArticleDTO> newsArticleDTOs = this.convertNewsArticlesToNewsArticleDTOs(newsArticlesList,convertCriteria);
		
		NewsArticlePageDTO newsArticlePageDTO = new NewsArticlePageDTO();
		newsArticlePageDTO.setNewsArticles(newsArticleDTOs);
		newsArticlePageDTO.setTotalElements(newsArticles.getTotalElements());
		return ResponseEntity.ok(newsArticlePageDTO);
	}

	public List<NewsArticleDTO> convertNewsArticlesToNewsArticleDTOs(List<NewsArticle> newsArticles, NewsArticleConvertCriteriaDTO convertCriteria) {
		
		List<NewsArticleDTO> newsArticleDTOs = new ArrayList<NewsArticleDTO>();
		
		for (NewsArticle newsArticle : newsArticles) {
			newsArticleDTOs.add(convertNewsArticleToNewsArticleDTO(newsArticle,convertCriteria));
		}
		
		return newsArticleDTOs;

	}
	
	public NewsArticleDTO convertNewsArticleToNewsArticleDTO(NewsArticle newsArticle, NewsArticleConvertCriteriaDTO convertCriteria) {
		
		NewsArticleDTO newsArticleDTO = new NewsArticleDTO();
		
		newsArticleDTO.setNewsArticleId(newsArticle.getNewsArticleId());

	
		newsArticleDTO.setTitle(newsArticle.getTitle());

	
		newsArticleDTO.setContent(newsArticle.getContent());

	
		newsArticleDTO.setPublicationDate(newsArticle.getPublicationDate());

	

		
		return newsArticleDTO;
	}

	public ResultDTO updateNewsArticle(NewsArticleDTO newsArticleDTO, RequestDTO requestDTO) {
		
		NewsArticle newsArticle = newsArticleDao.getById(newsArticleDTO.getNewsArticleId());

		newsArticle.setNewsArticleId(ControllerUtils.setValue(newsArticle.getNewsArticleId(), newsArticleDTO.getNewsArticleId()));

		newsArticle.setTitle(ControllerUtils.setValue(newsArticle.getTitle(), newsArticleDTO.getTitle()));

		newsArticle.setContent(ControllerUtils.setValue(newsArticle.getContent(), newsArticleDTO.getContent()));

		newsArticle.setPublicationDate(ControllerUtils.setValue(newsArticle.getPublicationDate(), newsArticleDTO.getPublicationDate()));



        newsArticle = newsArticleDao.save(newsArticle);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public NewsArticleDTO getNewsArticleDTOById(Integer newsArticleId) {
	
		NewsArticle newsArticle = newsArticleDao.getById(newsArticleId);
			
		
		NewsArticleConvertCriteriaDTO convertCriteria = new NewsArticleConvertCriteriaDTO();
		return(this.convertNewsArticleToNewsArticleDTO(newsArticle,convertCriteria));
	}







}
