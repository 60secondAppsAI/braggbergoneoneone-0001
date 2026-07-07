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

import com.braggbergoneoneone.domain.EconomicIndicator;
import com.braggbergoneoneone.dto.EconomicIndicatorDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorSearchDTO;
import com.braggbergoneoneone.dto.EconomicIndicatorPageDTO;
import com.braggbergoneoneone.service.EconomicIndicatorService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/economicIndicator")
@RestController
public class EconomicIndicatorController {

	private final static Logger logger = LoggerFactory.getLogger(EconomicIndicatorController.class);

	@Autowired
	EconomicIndicatorService economicIndicatorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<EconomicIndicator> getAll() {

		List<EconomicIndicator> economicIndicators = economicIndicatorService.findAll();
		
		return economicIndicators;	
	}

	@GetMapping(value = "/{economicIndicatorId}")
	@ResponseBody
	public EconomicIndicatorDTO getEconomicIndicator(@PathVariable Integer economicIndicatorId) {
		
		return (economicIndicatorService.getEconomicIndicatorDTOById(economicIndicatorId));
	}

 	@RequestMapping(value = "/addEconomicIndicator", method = RequestMethod.POST)
	public ResponseEntity<?> addEconomicIndicator(@RequestBody EconomicIndicatorDTO economicIndicatorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = economicIndicatorService.addEconomicIndicator(economicIndicatorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/economicIndicators")
	public ResponseEntity<EconomicIndicatorPageDTO> getEconomicIndicators(EconomicIndicatorSearchDTO economicIndicatorSearchDTO) {
 
		return economicIndicatorService.getEconomicIndicators(economicIndicatorSearchDTO);
	}	

	@RequestMapping(value = "/updateEconomicIndicator", method = RequestMethod.POST)
	public ResponseEntity<?> updateEconomicIndicator(@RequestBody EconomicIndicatorDTO economicIndicatorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = economicIndicatorService.updateEconomicIndicator(economicIndicatorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
