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

import com.braggbergoneoneone.domain.Analyst;
import com.braggbergoneoneone.dto.AnalystDTO;
import com.braggbergoneoneone.dto.AnalystSearchDTO;
import com.braggbergoneoneone.dto.AnalystPageDTO;
import com.braggbergoneoneone.service.AnalystService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/analyst")
@RestController
public class AnalystController {

	private final static Logger logger = LoggerFactory.getLogger(AnalystController.class);

	@Autowired
	AnalystService analystService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Analyst> getAll() {

		List<Analyst> analysts = analystService.findAll();
		
		return analysts;	
	}

	@GetMapping(value = "/{analystId}")
	@ResponseBody
	public AnalystDTO getAnalyst(@PathVariable Integer analystId) {
		
		return (analystService.getAnalystDTOById(analystId));
	}

 	@RequestMapping(value = "/addAnalyst", method = RequestMethod.POST)
	public ResponseEntity<?> addAnalyst(@RequestBody AnalystDTO analystDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = analystService.addAnalyst(analystDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/analysts")
	public ResponseEntity<AnalystPageDTO> getAnalysts(AnalystSearchDTO analystSearchDTO) {
 
		return analystService.getAnalysts(analystSearchDTO);
	}	

	@RequestMapping(value = "/updateAnalyst", method = RequestMethod.POST)
	public ResponseEntity<?> updateAnalyst(@RequestBody AnalystDTO analystDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = analystService.updateAnalyst(analystDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
