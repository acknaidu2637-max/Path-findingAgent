package com.pathfinderApplication.PathFinderApplication.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AlgorithmComparisonResponse {
	
	private List<AlgorithmPerformanceDTO> results;
	private String fastestAlgorithm;
	private String leastExploredAlgorithm;
}
