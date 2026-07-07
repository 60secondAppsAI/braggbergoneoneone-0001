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

import com.braggbergoneoneone.domain.MarketSector;
import com.braggbergoneoneone.dto.MarketSectorDTO;
import com.braggbergoneoneone.dto.MarketSectorSearchDTO;
import com.braggbergoneoneone.dto.MarketSectorPageDTO;
import com.braggbergoneoneone.service.MarketSectorService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/marketSector")
@RestController
public class MarketSectorController {

	private final static Logger logger = LoggerFactory.getLogger(MarketSectorController.class);

	@Autowired
	MarketSectorService marketSectorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<MarketSector> getAll() {

		List<MarketSector> marketSectors = marketSectorService.findAll();
		
		return marketSectors;	
	}

	@GetMapping(value = "/{marketSectorId}")
	@ResponseBody
	public MarketSectorDTO getMarketSector(@PathVariable Integer marketSectorId) {
		
		return (marketSectorService.getMarketSectorDTOById(marketSectorId));
	}

 	@RequestMapping(value = "/addMarketSector", method = RequestMethod.POST)
	public ResponseEntity<?> addMarketSector(@RequestBody MarketSectorDTO marketSectorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketSectorService.addMarketSector(marketSectorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/marketSectors")
	public ResponseEntity<MarketSectorPageDTO> getMarketSectors(MarketSectorSearchDTO marketSectorSearchDTO) {
 
		return marketSectorService.getMarketSectors(marketSectorSearchDTO);
	}	

	@RequestMapping(value = "/updateMarketSector", method = RequestMethod.POST)
	public ResponseEntity<?> updateMarketSector(@RequestBody MarketSectorDTO marketSectorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketSectorService.updateMarketSector(marketSectorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
