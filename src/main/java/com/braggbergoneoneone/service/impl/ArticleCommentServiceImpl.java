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
import com.braggbergoneoneone.dao.ArticleCommentDAO;
import com.braggbergoneoneone.domain.ArticleComment;
import com.braggbergoneoneone.dto.ArticleCommentDTO;
import com.braggbergoneoneone.dto.ArticleCommentSearchDTO;
import com.braggbergoneoneone.dto.ArticleCommentPageDTO;
import com.braggbergoneoneone.dto.ArticleCommentConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.ArticleCommentService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class ArticleCommentServiceImpl extends GenericServiceImpl<ArticleComment, Integer> implements ArticleCommentService {

    private final static Logger logger = LoggerFactory.getLogger(ArticleCommentServiceImpl.class);

	@Autowired
	ArticleCommentDAO articleCommentDao;

	


	@Override
	public GenericDAO<ArticleComment, Integer> getDAO() {
		return (GenericDAO<ArticleComment, Integer>) articleCommentDao;
	}
	
	public List<ArticleComment> findAll () {
		List<ArticleComment> articleComments = articleCommentDao.findAll();
		
		return articleComments;	
		
	}

	public ResultDTO addArticleComment(ArticleCommentDTO articleCommentDTO, RequestDTO requestDTO) {

		ArticleComment articleComment = new ArticleComment();

		articleComment.setArticleCommentId(articleCommentDTO.getArticleCommentId());


		articleComment.setContent(articleCommentDTO.getContent());


		articleComment.setCommentDate(articleCommentDTO.getCommentDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		articleComment = articleCommentDao.save(articleComment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ArticleComment> getAllArticleComments(Pageable pageable) {
		return articleCommentDao.findAll(pageable);
	}

	public Page<ArticleComment> getAllArticleComments(Specification<ArticleComment> spec, Pageable pageable) {
		return articleCommentDao.findAll(spec, pageable);
	}

	public ResponseEntity<ArticleCommentPageDTO> getArticleComments(ArticleCommentSearchDTO articleCommentSearchDTO) {
	
			Integer articleCommentId = articleCommentSearchDTO.getArticleCommentId(); 
 			String content = articleCommentSearchDTO.getContent(); 
   			String sortBy = articleCommentSearchDTO.getSortBy();
			String sortOrder = articleCommentSearchDTO.getSortOrder();
			String searchQuery = articleCommentSearchDTO.getSearchQuery();
			Integer page = articleCommentSearchDTO.getPage();
			Integer size = articleCommentSearchDTO.getSize();

	        Specification<ArticleComment> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, articleCommentId, "articleCommentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, content, "content"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("content")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ArticleComment> articleComments = this.getAllArticleComments(spec, pageable);
		
		//System.out.println(String.valueOf(articleComments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(articleComments.getTotalPages()));
		
		List<ArticleComment> articleCommentsList = articleComments.getContent();
		
		ArticleCommentConvertCriteriaDTO convertCriteria = new ArticleCommentConvertCriteriaDTO();
		List<ArticleCommentDTO> articleCommentDTOs = this.convertArticleCommentsToArticleCommentDTOs(articleCommentsList,convertCriteria);
		
		ArticleCommentPageDTO articleCommentPageDTO = new ArticleCommentPageDTO();
		articleCommentPageDTO.setArticleComments(articleCommentDTOs);
		articleCommentPageDTO.setTotalElements(articleComments.getTotalElements());
		return ResponseEntity.ok(articleCommentPageDTO);
	}

	public List<ArticleCommentDTO> convertArticleCommentsToArticleCommentDTOs(List<ArticleComment> articleComments, ArticleCommentConvertCriteriaDTO convertCriteria) {
		
		List<ArticleCommentDTO> articleCommentDTOs = new ArrayList<ArticleCommentDTO>();
		
		for (ArticleComment articleComment : articleComments) {
			articleCommentDTOs.add(convertArticleCommentToArticleCommentDTO(articleComment,convertCriteria));
		}
		
		return articleCommentDTOs;

	}
	
	public ArticleCommentDTO convertArticleCommentToArticleCommentDTO(ArticleComment articleComment, ArticleCommentConvertCriteriaDTO convertCriteria) {
		
		ArticleCommentDTO articleCommentDTO = new ArticleCommentDTO();
		
		articleCommentDTO.setArticleCommentId(articleComment.getArticleCommentId());

	
		articleCommentDTO.setContent(articleComment.getContent());

	
		articleCommentDTO.setCommentDate(articleComment.getCommentDate());

	

		
		return articleCommentDTO;
	}

	public ResultDTO updateArticleComment(ArticleCommentDTO articleCommentDTO, RequestDTO requestDTO) {
		
		ArticleComment articleComment = articleCommentDao.getById(articleCommentDTO.getArticleCommentId());

		articleComment.setArticleCommentId(ControllerUtils.setValue(articleComment.getArticleCommentId(), articleCommentDTO.getArticleCommentId()));

		articleComment.setContent(ControllerUtils.setValue(articleComment.getContent(), articleCommentDTO.getContent()));

		articleComment.setCommentDate(ControllerUtils.setValue(articleComment.getCommentDate(), articleCommentDTO.getCommentDate()));



        articleComment = articleCommentDao.save(articleComment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ArticleCommentDTO getArticleCommentDTOById(Integer articleCommentId) {
	
		ArticleComment articleComment = articleCommentDao.getById(articleCommentId);
			
		
		ArticleCommentConvertCriteriaDTO convertCriteria = new ArticleCommentConvertCriteriaDTO();
		return(this.convertArticleCommentToArticleCommentDTO(articleComment,convertCriteria));
	}







}
