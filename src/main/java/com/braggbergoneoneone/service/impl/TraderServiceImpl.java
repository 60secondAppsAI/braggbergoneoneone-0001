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
import com.braggbergoneoneone.dao.TraderDAO;
import com.braggbergoneoneone.domain.Trader;
import com.braggbergoneoneone.dto.TraderDTO;
import com.braggbergoneoneone.dto.TraderSearchDTO;
import com.braggbergoneoneone.dto.TraderPageDTO;
import com.braggbergoneoneone.dto.TraderConvertCriteriaDTO;
import com.braggbergoneoneone.dto.common.RequestDTO;
import com.braggbergoneoneone.dto.common.ResultDTO;
import com.braggbergoneoneone.service.TraderService;
import com.braggbergoneoneone.util.ControllerUtils;





@Service
public class TraderServiceImpl extends GenericServiceImpl<Trader, Integer> implements TraderService {

    private final static Logger logger = LoggerFactory.getLogger(TraderServiceImpl.class);

	@Autowired
	TraderDAO traderDao;

	


	@Override
	public GenericDAO<Trader, Integer> getDAO() {
		return (GenericDAO<Trader, Integer>) traderDao;
	}
	
	public List<Trader> findAll () {
		List<Trader> traders = traderDao.findAll();
		
		return traders;	
		
	}

	public ResultDTO addTrader(TraderDTO traderDTO, RequestDTO requestDTO) {

		Trader trader = new Trader();

		trader.setTraderId(traderDTO.getTraderId());


		trader.setFirstName(traderDTO.getFirstName());


		trader.setLastName(traderDTO.getLastName());


		trader.setEmail(traderDTO.getEmail());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		trader = traderDao.save(trader);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Trader> getAllTraders(Pageable pageable) {
		return traderDao.findAll(pageable);
	}

	public Page<Trader> getAllTraders(Specification<Trader> spec, Pageable pageable) {
		return traderDao.findAll(spec, pageable);
	}

	public ResponseEntity<TraderPageDTO> getTraders(TraderSearchDTO traderSearchDTO) {
	
			Integer traderId = traderSearchDTO.getTraderId(); 
 			String firstName = traderSearchDTO.getFirstName(); 
 			String lastName = traderSearchDTO.getLastName(); 
 			String email = traderSearchDTO.getEmail(); 
 			String sortBy = traderSearchDTO.getSortBy();
			String sortOrder = traderSearchDTO.getSortOrder();
			String searchQuery = traderSearchDTO.getSearchQuery();
			Integer page = traderSearchDTO.getPage();
			Integer size = traderSearchDTO.getSize();

	        Specification<Trader> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, traderId, "traderId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, firstName, "firstName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, lastName, "lastName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, email, "email"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("firstName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("lastName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("email")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Trader> traders = this.getAllTraders(spec, pageable);
		
		//System.out.println(String.valueOf(traders.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(traders.getTotalPages()));
		
		List<Trader> tradersList = traders.getContent();
		
		TraderConvertCriteriaDTO convertCriteria = new TraderConvertCriteriaDTO();
		List<TraderDTO> traderDTOs = this.convertTradersToTraderDTOs(tradersList,convertCriteria);
		
		TraderPageDTO traderPageDTO = new TraderPageDTO();
		traderPageDTO.setTraders(traderDTOs);
		traderPageDTO.setTotalElements(traders.getTotalElements());
		return ResponseEntity.ok(traderPageDTO);
	}

	public List<TraderDTO> convertTradersToTraderDTOs(List<Trader> traders, TraderConvertCriteriaDTO convertCriteria) {
		
		List<TraderDTO> traderDTOs = new ArrayList<TraderDTO>();
		
		for (Trader trader : traders) {
			traderDTOs.add(convertTraderToTraderDTO(trader,convertCriteria));
		}
		
		return traderDTOs;

	}
	
	public TraderDTO convertTraderToTraderDTO(Trader trader, TraderConvertCriteriaDTO convertCriteria) {
		
		TraderDTO traderDTO = new TraderDTO();
		
		traderDTO.setTraderId(trader.getTraderId());

	
		traderDTO.setFirstName(trader.getFirstName());

	
		traderDTO.setLastName(trader.getLastName());

	
		traderDTO.setEmail(trader.getEmail());

	

		
		return traderDTO;
	}

	public ResultDTO updateTrader(TraderDTO traderDTO, RequestDTO requestDTO) {
		
		Trader trader = traderDao.getById(traderDTO.getTraderId());

		trader.setTraderId(ControllerUtils.setValue(trader.getTraderId(), traderDTO.getTraderId()));

		trader.setFirstName(ControllerUtils.setValue(trader.getFirstName(), traderDTO.getFirstName()));

		trader.setLastName(ControllerUtils.setValue(trader.getLastName(), traderDTO.getLastName()));

		trader.setEmail(ControllerUtils.setValue(trader.getEmail(), traderDTO.getEmail()));



        trader = traderDao.save(trader);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TraderDTO getTraderDTOById(Integer traderId) {
	
		Trader trader = traderDao.getById(traderId);
			
		
		TraderConvertCriteriaDTO convertCriteria = new TraderConvertCriteriaDTO();
		return(this.convertTraderToTraderDTO(trader,convertCriteria));
	}







}
