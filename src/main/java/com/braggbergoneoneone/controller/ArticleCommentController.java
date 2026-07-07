package com.braggbergoneoneone.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggbergoneoneone.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggbergoneoneone.domain.ArticleComment;
import com.braggbergoneoneone.dto.ArticleCommentDTO;
import com.braggbergoneoneone.dto.ArticleCommentSearchDTO;
import com.braggbergoneoneone.dto.ArticleCommentPageDTO;
import com.braggbergoneoneone.service.ArticleCommentService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/articleComment")
@RestController
public class ArticleCommentController {

	private final static Logger logger = LoggerFactory.getLogger(ArticleCommentController.class);

	@Autowired
	ArticleCommentService articleCommentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ArticleComment> getAll() {

		List<ArticleComment> articleComments = articleCommentService.findAll();
		
		return articleComments;	
	}

	@GetMapping(value = "/{articleCommentId}")
	@ResponseBody
	public ArticleCommentDTO getArticleComment(@PathVariable Integer articleCommentId) {
		
		return (articleCommentService.getArticleCommentDTOById(articleCommentId));
	}

 	@RequestMapping(value = "/addArticleComment", method = RequestMethod.POST)
	public ResponseEntity<?> addArticleComment(@RequestBody ArticleCommentDTO articleCommentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = articleCommentService.addArticleComment(articleCommentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/articleComments")
	public ResponseEntity<ArticleCommentPageDTO> getArticleComments(ArticleCommentSearchDTO articleCommentSearchDTO) {
 
		return articleCommentService.getArticleComments(articleCommentSearchDTO);
	}	

	@RequestMapping(value = "/updateArticleComment", method = RequestMethod.POST)
	public ResponseEntity<?> updateArticleComment(@RequestBody ArticleCommentDTO articleCommentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = articleCommentService.updateArticleComment(articleCommentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
