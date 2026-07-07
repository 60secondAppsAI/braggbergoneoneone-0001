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

import com.braggbergoneoneone.domain.AnalystRecommendation;
import com.braggbergoneoneone.dto.AnalystRecommendationDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationSearchDTO;
import com.braggbergoneoneone.dto.AnalystRecommendationPageDTO;
import com.braggbergoneoneone.service.AnalystRecommendationService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/analystRecommendation")
@RestController
public class AnalystRecommendationController {

	private final static Logger logger = LoggerFactory.getLogger(AnalystRecommendationController.class);

	@Autowired
	AnalystRecommendationService analystRecommendationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AnalystRecommendation> getAll() {

		List<AnalystRecommendation> analystRecommendations = analystRecommendationService.findAll();
		
		return analystRecommendations;	
	}

	@GetMapping(value = "/{analystRecommendationId}")
	@ResponseBody
	public AnalystRecommendationDTO getAnalystRecommendation(@PathVariable Integer analystRecommendationId) {
		
		return (analystRecommendationService.getAnalystRecommendationDTOById(analystRecommendationId));
	}

 	@RequestMapping(value = "/addAnalystRecommendation", method = RequestMethod.POST)
	public ResponseEntity<?> addAnalystRecommendation(@RequestBody AnalystRecommendationDTO analystRecommendationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = analystRecommendationService.addAnalystRecommendation(analystRecommendationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/analystRecommendations")
	public ResponseEntity<AnalystRecommendationPageDTO> getAnalystRecommendations(AnalystRecommendationSearchDTO analystRecommendationSearchDTO) {
 
		return analystRecommendationService.getAnalystRecommendations(analystRecommendationSearchDTO);
	}	

	@RequestMapping(value = "/updateAnalystRecommendation", method = RequestMethod.POST)
	public ResponseEntity<?> updateAnalystRecommendation(@RequestBody AnalystRecommendationDTO analystRecommendationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = analystRecommendationService.updateAnalystRecommendation(analystRecommendationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
