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

import com.braggbergoneoneone.domain.StockSector;
import com.braggbergoneoneone.dto.StockSectorDTO;
import com.braggbergoneoneone.dto.StockSectorSearchDTO;
import com.braggbergoneoneone.dto.StockSectorPageDTO;
import com.braggbergoneoneone.service.StockSectorService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/stockSector")
@RestController
public class StockSectorController {

	private final static Logger logger = LoggerFactory.getLogger(StockSectorController.class);

	@Autowired
	StockSectorService stockSectorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<StockSector> getAll() {

		List<StockSector> stockSectors = stockSectorService.findAll();
		
		return stockSectors;	
	}

	@GetMapping(value = "/{stockSectorId}")
	@ResponseBody
	public StockSectorDTO getStockSector(@PathVariable Integer stockSectorId) {
		
		return (stockSectorService.getStockSectorDTOById(stockSectorId));
	}

 	@RequestMapping(value = "/addStockSector", method = RequestMethod.POST)
	public ResponseEntity<?> addStockSector(@RequestBody StockSectorDTO stockSectorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = stockSectorService.addStockSector(stockSectorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/stockSectors")
	public ResponseEntity<StockSectorPageDTO> getStockSectors(StockSectorSearchDTO stockSectorSearchDTO) {
 
		return stockSectorService.getStockSectors(stockSectorSearchDTO);
	}	

	@RequestMapping(value = "/updateStockSector", method = RequestMethod.POST)
	public ResponseEntity<?> updateStockSector(@RequestBody StockSectorDTO stockSectorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = stockSectorService.updateStockSector(stockSectorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
