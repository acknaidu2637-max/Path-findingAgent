package com.pathfinderApplication.PathFinderApplication.dto;

import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AlgorithmPerformanceDTO {
	private String algorithm;
	private boolean pathFound;
	private int pathLength;
	private int nodesExplored;
	private long executionTimeNanos;
	
	public AlgorithmPerformanceDTO(SearchResult result) {
		this.pathLength = result.isPathFound()?result.getPath().size() - 1:0;
		this.pathFound = result.isPathFound();
		this.nodesExplored = result.getNodesExplored();
		this.executionTimeNanos = result.getExecutionTimeNanos();
		this.algorithm = result.getAlgorithm();
	}
}
