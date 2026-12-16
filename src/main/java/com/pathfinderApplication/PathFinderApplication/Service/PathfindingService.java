package com.pathfinderApplication.PathFinderApplication.Service;

import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.pathfinderApplication.PathFinderApplication.algorithm.AStarAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.BFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.DFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.GreedyBestFirstAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.PathfindingAlgorithm;
import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;


@Service
public class PathfindingService {

	private final Map<String,PathfindingAlgorithm> algorithms;
	
	private final GridValidationService gridValidationService;
	public PathfindingService(BFSAlgorithm bfs,DFSAlgorithm dfs,AStarAlgorithm aStar,GreedyBestFirstAlgorithm greedy,GridValidationService gridValidationService) {
	
		    this.algorithms = Map.of("BFS",bfs,"DFS",dfs,"ASTAR",aStar,"GREEDY",greedy);
		    this.gridValidationService = gridValidationService;
	}
	
	public SearchResult findPath(Grid grid,Cell start,Cell destination,String algorithmName) {
		
		gridValidationService.validateGrid(grid,start,destination);
		if(algorithmName == null || algorithmName.isBlank()) {
			throw new IllegalArgumentException("Algorithm name cannot be null");
		}
		algorithmName = algorithmName.trim().toUpperCase();
		PathfindingAlgorithm selectedAlgorithm = algorithms.get(algorithmName);
		
		if(selectedAlgorithm == null)
			 throw new IllegalArgumentException("Unsupported Algorithm: " + algorithmName);
		
		return selectedAlgorithm.findPath(grid,start,destination);
	}
	
	public Set<String> getAvailableAlgorithms(){
		return algorithms.keySet();
	}
	
}
