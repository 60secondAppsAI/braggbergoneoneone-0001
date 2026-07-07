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

import com.braggbergoneoneone.domain.Author;
import com.braggbergoneoneone.dto.AuthorDTO;
import com.braggbergoneoneone.dto.AuthorSearchDTO;
import com.braggbergoneoneone.dto.AuthorPageDTO;
import com.braggbergoneoneone.service.AuthorService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/author")
@RestController
public class AuthorController {

	private final static Logger logger = LoggerFactory.getLogger(AuthorController.class);

	@Autowired
	AuthorService authorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Author> getAll() {

		List<Author> authors = authorService.findAll();
		
		return authors;	
	}

	@GetMapping(value = "/{authorId}")
	@ResponseBody
	public AuthorDTO getAuthor(@PathVariable Integer authorId) {
		
		return (authorService.getAuthorDTOById(authorId));
	}

 	@RequestMapping(value = "/addAuthor", method = RequestMethod.POST)
	public ResponseEntity<?> addAuthor(@RequestBody AuthorDTO authorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = authorService.addAuthor(authorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/authors")
	public ResponseEntity<AuthorPageDTO> getAuthors(AuthorSearchDTO authorSearchDTO) {
 
		return authorService.getAuthors(authorSearchDTO);
	}	

	@RequestMapping(value = "/updateAuthor", method = RequestMethod.POST)
	public ResponseEntity<?> updateAuthor(@RequestBody AuthorDTO authorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = authorService.updateAuthor(authorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
