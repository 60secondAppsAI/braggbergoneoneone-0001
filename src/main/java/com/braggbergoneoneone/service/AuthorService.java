package com.braggbergoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbergoneoneone.domain.Author;
import com.braggbergoneoneone.dto.AuthorDTO;
import com.braggbergoneoneone.dto.AuthorSearchDTO;
import com.braggbergoneoneone.dto.AuthorPageDTO;
import com.braggbergoneoneone.dto.AuthorConvertCriteriaDTO;
import com.braggbergoneoneone.service.GenericService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AuthorService extends GenericService<Author, Integer> {

	List<Author> findAll();

	ResultDTO addAuthor(AuthorDTO authorDTO, RequestDTO requestDTO);

	ResultDTO updateAuthor(AuthorDTO authorDTO, RequestDTO requestDTO);

    Page<Author> getAllAuthors(Pageable pageable);

    Page<Author> getAllAuthors(Specification<Author> spec, Pageable pageable);

	ResponseEntity<AuthorPageDTO> getAuthors(AuthorSearchDTO authorSearchDTO);
	
	List<AuthorDTO> convertAuthorsToAuthorDTOs(List<Author> authors, AuthorConvertCriteriaDTO convertCriteria);

	AuthorDTO getAuthorDTOById(Integer authorId);







}





