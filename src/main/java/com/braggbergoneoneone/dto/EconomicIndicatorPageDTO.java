package com.braggbergoneoneone.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EconomicIndicatorPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<EconomicIndicatorDTO> economicIndicators;
}





