package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.ArticleComment;
import com.braggbergoneoneone.dto.ArticleCommentDTO;
import com.braggbergoneoneone.dto.ArticleCommentSearchDTO;
import com.braggbergoneoneone.dto.ArticleCommentPageDTO;
import com.braggbergoneoneone.dto.ArticleCommentConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ArticleCommentService extends GenericService<ArticleComment, Integer> {

	List<ArticleComment> findAll();

	ResultDTO addArticleComment(ArticleCommentDTO articleCommentDTO, RequestDTO requestDTO);

	ResultDTO updateArticleComment(ArticleCommentDTO articleCommentDTO, RequestDTO requestDTO);

    Page<ArticleComment> getAllArticleComments(Pageable pageable);

    Page<ArticleComment> getAllArticleComments(Specification<ArticleComment> spec, Pageable pageable);

	ResponseEntity<ArticleCommentPageDTO> getArticleComments(ArticleCommentSearchDTO articleCommentSearchDTO);
	
	List<ArticleCommentDTO> convertArticleCommentsToArticleCommentDTOs(List<ArticleComment> articleComments, ArticleCommentConvertCriteriaDTO convertCriteria);

	ArticleCommentDTO getArticleCommentDTOById(Integer articleCommentId);







}





