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

import com.braggbergoneoneone.domain.Dividend;
import com.braggbergoneoneone.dto.DividendDTO;
import com.braggbergoneoneone.dto.DividendSearchDTO;
import com.braggbergoneoneone.dto.DividendPageDTO;
import com.braggbergoneoneone.service.DividendService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/dividend")
@RestController
public class DividendController {

	private final static Logger logger = LoggerFactory.getLogger(DividendController.class);

	@Autowired
	DividendService dividendService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Dividend> getAll() {

		List<Dividend> dividends = dividendService.findAll();
		
		return dividends;	
	}

	@GetMapping(value = "/{dividendId}")
	@ResponseBody
	public DividendDTO getDividend(@PathVariable Integer dividendId) {
		
		return (dividendService.getDividendDTOById(dividendId));
	}

 	@RequestMapping(value = "/addDividend", method = RequestMethod.POST)
	public ResponseEntity<?> addDividend(@RequestBody DividendDTO dividendDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = dividendService.addDividend(dividendDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/dividends")
	public ResponseEntity<DividendPageDTO> getDividends(DividendSearchDTO dividendSearchDTO) {
 
		return dividendService.getDividends(dividendSearchDTO);
	}	

	@RequestMapping(value = "/updateDividend", method = RequestMethod.POST)
	public ResponseEntity<?> updateDividend(@RequestBody DividendDTO dividendDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = dividendService.updateDividend(dividendDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
