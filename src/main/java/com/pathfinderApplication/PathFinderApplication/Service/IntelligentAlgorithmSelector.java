package com.pathfinderApplication.PathFinderApplication.Service;

import org.springframework.stereotype.Service;

import com.pathfinderApplication.PathFinderApplication.dto.GridAnalysisDTO;


@Service
public class IntelligentAlgorithmSelector {
	
	public String selectAlgorithm(GridAnalysisDTO analysis) {
		if(analysis == null) {
			throw new IllegalArgumentException("Grid analysis cannot be null");
		}
		if(analysis.getTotalCells() <= 100) {
			return "BFS";
		}
		else {
			return "ASTAR";
		}
	}
}
