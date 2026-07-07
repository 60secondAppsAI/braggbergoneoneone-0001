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
import com.braggbergoneoneone.dao.AuthorDAO;
import com.braggbergoneoneone.domain.Author;
import com.braggbergoneoneone.dto.AuthorDTO;
import com.braggbergoneoneone.dto.AuthorSearchDTO;
import com.braggbergoneoneone.dto.AuthorPageDTO;
import com.braggbergoneoneone.dto.AuthorConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.AuthorService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class AuthorServiceImpl extends GenericServiceImpl<Author, Integer> implements AuthorService {

    private final static Logger logger = LoggerFactory.getLogger(AuthorServiceImpl.class);

	@Autowired
	AuthorDAO authorDao;

	


	@Override
	public GenericDAO<Author, Integer> getDAO() {
		return (GenericDAO<Author, Integer>) authorDao;
	}
	
	public List<Author> findAll () {
		List<Author> authors = authorDao.findAll();
		
		return authors;	
		
	}

	public ResultDTO addAuthor(AuthorDTO authorDTO, RequestDTO requestDTO) {

		Author author = new Author();

		author.setAuthorId(authorDTO.getAuthorId());


		author.setFirstName(authorDTO.getFirstName());


		author.setLastName(authorDTO.getLastName());


		author.setBio(authorDTO.getBio());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		author = authorDao.save(author);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Author> getAllAuthors(Pageable pageable) {
		return authorDao.findAll(pageable);
	}

	public Page<Author> getAllAuthors(Specification<Author> spec, Pageable pageable) {
		return authorDao.findAll(spec, pageable);
	}

	public ResponseEntity<AuthorPageDTO> getAuthors(AuthorSearchDTO authorSearchDTO) {
	
			Integer authorId = authorSearchDTO.getAuthorId(); 
 			String firstName = authorSearchDTO.getFirstName(); 
 			String lastName = authorSearchDTO.getLastName(); 
 			String bio = authorSearchDTO.getBio(); 
 			String sortBy = authorSearchDTO.getSortBy();
			String sortOrder = authorSearchDTO.getSortOrder();
			String searchQuery = authorSearchDTO.getSearchQuery();
			Integer page = authorSearchDTO.getPage();
			Integer size = authorSearchDTO.getSize();

	        Specification<Author> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, authorId, "authorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, firstName, "firstName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, lastName, "lastName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, bio, "bio"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("firstName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("lastName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("bio")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Author> authors = this.getAllAuthors(spec, pageable);
		
		//System.out.println(String.valueOf(authors.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(authors.getTotalPages()));
		
		List<Author> authorsList = authors.getContent();
		
		AuthorConvertCriteriaDTO convertCriteria = new AuthorConvertCriteriaDTO();
		List<AuthorDTO> authorDTOs = this.convertAuthorsToAuthorDTOs(authorsList,convertCriteria);
		
		AuthorPageDTO authorPageDTO = new AuthorPageDTO();
		authorPageDTO.setAuthors(authorDTOs);
		authorPageDTO.setTotalElements(authors.getTotalElements());
		return ResponseEntity.ok(authorPageDTO);
	}

	public List<AuthorDTO> convertAuthorsToAuthorDTOs(List<Author> authors, AuthorConvertCriteriaDTO convertCriteria) {
		
		List<AuthorDTO> authorDTOs = new ArrayList<AuthorDTO>();
		
		for (Author author : authors) {
			authorDTOs.add(convertAuthorToAuthorDTO(author,convertCriteria));
		}
		
		return authorDTOs;

	}
	
	public AuthorDTO convertAuthorToAuthorDTO(Author author, AuthorConvertCriteriaDTO convertCriteria) {
		
		AuthorDTO authorDTO = new AuthorDTO();
		
		authorDTO.setAuthorId(author.getAuthorId());

	
		authorDTO.setFirstName(author.getFirstName());

	
		authorDTO.setLastName(author.getLastName());

	
		authorDTO.setBio(author.getBio());

	

		
		return authorDTO;
	}

	public ResultDTO updateAuthor(AuthorDTO authorDTO, RequestDTO requestDTO) {
		
		Author author = authorDao.getById(authorDTO.getAuthorId());

		author.setAuthorId(ControllerUtils.setValue(author.getAuthorId(), authorDTO.getAuthorId()));

		author.setFirstName(ControllerUtils.setValue(author.getFirstName(), authorDTO.getFirstName()));

		author.setLastName(ControllerUtils.setValue(author.getLastName(), authorDTO.getLastName()));

		author.setBio(ControllerUtils.setValue(author.getBio(), authorDTO.getBio()));



        author = authorDao.save(author);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AuthorDTO getAuthorDTOById(Integer authorId) {
	
		Author author = authorDao.getById(authorId);
			
		
		AuthorConvertCriteriaDTO convertCriteria = new AuthorConvertCriteriaDTO();
		return(this.convertAuthorToAuthorDTO(author,convertCriteria));
	}







}
