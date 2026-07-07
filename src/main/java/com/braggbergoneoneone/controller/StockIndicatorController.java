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

import com.braggbergoneoneone.domain.StockIndicator;
import com.braggbergoneoneone.dto.StockIndicatorDTO;
import com.braggbergoneoneone.dto.StockIndicatorSearchDTO;
import com.braggbergoneoneone.dto.StockIndicatorPageDTO;
import com.braggbergoneoneone.service.StockIndicatorService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/stockIndicator")
@RestController
public class StockIndicatorController {

	private final static Logger logger = LoggerFactory.getLogger(StockIndicatorController.class);

	@Autowired
	StockIndicatorService stockIndicatorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<StockIndicator> getAll() {

		List<StockIndicator> stockIndicators = stockIndicatorService.findAll();
		
		return stockIndicators;	
	}

	@GetMapping(value = "/{stockIndicatorId}")
	@ResponseBody
	public StockIndicatorDTO getStockIndicator(@PathVariable Integer stockIndicatorId) {
		
		return (stockIndicatorService.getStockIndicatorDTOById(stockIndicatorId));
	}

 	@RequestMapping(value = "/addStockIndicator", method = RequestMethod.POST)
	public ResponseEntity<?> addStockIndicator(@RequestBody StockIndicatorDTO stockIndicatorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = stockIndicatorService.addStockIndicator(stockIndicatorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/stockIndicators")
	public ResponseEntity<StockIndicatorPageDTO> getStockIndicators(StockIndicatorSearchDTO stockIndicatorSearchDTO) {
 
		return stockIndicatorService.getStockIndicators(stockIndicatorSearchDTO);
	}	

	@RequestMapping(value = "/updateStockIndicator", method = RequestMethod.POST)
	public ResponseEntity<?> updateStockIndicator(@RequestBody StockIndicatorDTO stockIndicatorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = stockIndicatorService.updateStockIndicator(stockIndicatorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
