package com.braggbergoneoneone.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AnalystPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<AnalystDTO> analysts;
}





