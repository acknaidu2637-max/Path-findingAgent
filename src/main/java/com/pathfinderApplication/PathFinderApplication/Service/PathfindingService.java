package com.pathfinderApplication.PathFinderApplication.Service;

import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.pathfinderApplication.PathFinderApplication.algorithm.AStarAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.BFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.DFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.GreedyBestFirstAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.PathfindingAlgorithm;
import com.pathfinderApplication.PathFinderApplication.dto.GridAnalysisDTO;
import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;


@Service
public class PathfindingService {

	private final Map<String,PathfindingAlgorithm> algorithms;
	
	private final GridValidationService gridValidationService;
	private final GridAnalysisService gridAnalysisService;
	private final IntelligentAlgorithmSelector intelligentAlgorithmSelector;
	public PathfindingService(BFSAlgorithm bfs,DFSAlgorithm dfs,AStarAlgorithm aStar,GreedyBestFirstAlgorithm greedy,GridValidationService gridValidationService,
			GridAnalysisService gridAnalysisService,IntelligentAlgorithmSelector intelligentAlgorithmSelector) {
	
		    this.algorithms = Map.of("BFS",bfs,"DFS",dfs,"ASTAR",aStar,"GREEDY",greedy);
		    this.gridValidationService = gridValidationService;
		    this.gridAnalysisService = gridAnalysisService;
		    this.intelligentAlgorithmSelector = intelligentAlgorithmSelector;
	}
	
	public SearchResult findPath(Grid grid,Cell start,Cell destination,String algorithmName) {
		
		gridValidationService.validateGrid(grid,start,destination);
		if(algorithmName == null || algorithmName.isBlank()) {
			throw new IllegalArgumentException("Algorithm name cannot be null or blank");
		}
		algorithmName = algorithmName.trim().toUpperCase();
		if(algorithmName.equals("AUTO")) {
			GridAnalysisDTO analysis = gridAnalysisService.analyzeGrid(grid,start,destination);
			
			algorithmName = intelligentAlgorithmSelector.selectAlgorithm(analysis);
		}
		PathfindingAlgorithm selectedAlgorithm = algorithms.get(algorithmName);
		
		if(selectedAlgorithm == null)
			 throw new IllegalArgumentException("Unsupported Algorithm: " + algorithmName);
		
		return selectedAlgorithm.findPath(grid,start,destination);
	}
	
	public Set<String> getAvailableAlgorithms(){
		return algorithms.keySet();
	}
	
}
