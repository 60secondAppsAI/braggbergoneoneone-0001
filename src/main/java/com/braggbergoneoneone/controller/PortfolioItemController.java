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

import com.braggbergoneoneone.domain.PortfolioItem;
import com.braggbergoneoneone.dto.PortfolioItemDTO;
import com.braggbergoneoneone.dto.PortfolioItemSearchDTO;
import com.braggbergoneoneone.dto.PortfolioItemPageDTO;
import com.braggbergoneoneone.service.PortfolioItemService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/portfolioItem")
@RestController
public class PortfolioItemController {

	private final static Logger logger = LoggerFactory.getLogger(PortfolioItemController.class);

	@Autowired
	PortfolioItemService portfolioItemService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PortfolioItem> getAll() {

		List<PortfolioItem> portfolioItems = portfolioItemService.findAll();
		
		return portfolioItems;	
	}

	@GetMapping(value = "/{portfolioItemId}")
	@ResponseBody
	public PortfolioItemDTO getPortfolioItem(@PathVariable Integer portfolioItemId) {
		
		return (portfolioItemService.getPortfolioItemDTOById(portfolioItemId));
	}

 	@RequestMapping(value = "/addPortfolioItem", method = RequestMethod.POST)
	public ResponseEntity<?> addPortfolioItem(@RequestBody PortfolioItemDTO portfolioItemDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = portfolioItemService.addPortfolioItem(portfolioItemDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/portfolioItems")
	public ResponseEntity<PortfolioItemPageDTO> getPortfolioItems(PortfolioItemSearchDTO portfolioItemSearchDTO) {
 
		return portfolioItemService.getPortfolioItems(portfolioItemSearchDTO);
	}	

	@RequestMapping(value = "/updatePortfolioItem", method = RequestMethod.POST)
	public ResponseEntity<?> updatePortfolioItem(@RequestBody PortfolioItemDTO portfolioItemDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = portfolioItemService.updatePortfolioItem(portfolioItemDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
