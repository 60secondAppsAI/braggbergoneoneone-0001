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

import com.braggbergoneoneone.domain.MarketExchange;
import com.braggbergoneoneone.dto.MarketExchangeDTO;
import com.braggbergoneoneone.dto.MarketExchangeSearchDTO;
import com.braggbergoneoneone.dto.MarketExchangePageDTO;
import com.braggbergoneoneone.service.MarketExchangeService;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/marketExchange")
@RestController
public class MarketExchangeController {

	private final static Logger logger = LoggerFactory.getLogger(MarketExchangeController.class);

	@Autowired
	MarketExchangeService marketExchangeService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<MarketExchange> getAll() {

		List<MarketExchange> marketExchanges = marketExchangeService.findAll();
		
		return marketExchanges;	
	}

	@GetMapping(value = "/{marketExchangeId}")
	@ResponseBody
	public MarketExchangeDTO getMarketExchange(@PathVariable Integer marketExchangeId) {
		
		return (marketExchangeService.getMarketExchangeDTOById(marketExchangeId));
	}

 	@RequestMapping(value = "/addMarketExchange", method = RequestMethod.POST)
	public ResponseEntity<?> addMarketExchange(@RequestBody MarketExchangeDTO marketExchangeDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketExchangeService.addMarketExchange(marketExchangeDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/marketExchanges")
	public ResponseEntity<MarketExchangePageDTO> getMarketExchanges(MarketExchangeSearchDTO marketExchangeSearchDTO) {
 
		return marketExchangeService.getMarketExchanges(marketExchangeSearchDTO);
	}	

	@RequestMapping(value = "/updateMarketExchange", method = RequestMethod.POST)
	public ResponseEntity<?> updateMarketExchange(@RequestBody MarketExchangeDTO marketExchangeDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = marketExchangeService.updateMarketExchange(marketExchangeDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
