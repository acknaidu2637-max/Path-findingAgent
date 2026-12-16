package com.pathfinderApplication.PathFinderApplication.dto;

import java.util.List;

import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

import lombok.Getter;

@Getter
public class PathfindingResponse {
	private List<Cell> path;
	private boolean pathFound;
	private int nodesExplored;
	private long executionTimeNanos;
	private String algorithm;
	
	public PathfindingResponse(SearchResult result) {
		this.path = result.getPath();
		this.pathFound = result.isPathFound();
		this.nodesExplored = result.getNodesExplored();
		this.executionTimeNanos = result.getExecutionTimeNanos();
		this.algorithm = result.getAlgorithm();
	}
}
