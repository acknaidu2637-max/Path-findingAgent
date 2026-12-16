package com.pathfinderApplication.PathFinderApplication.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pathfinderApplication.PathFinderApplication.algorithm.AStarAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.BFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.DFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.GreedyBestFirstAlgorithm;
import com.pathfinderApplication.PathFinderApplication.dto.AlgorithmComparisonResponse;
import com.pathfinderApplication.PathFinderApplication.dto.AlgorithmPerformanceDTO;
import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

@Service
public class AlgorithmComparisonService {
	private final BFSAlgorithm bfs;
	private final DFSAlgorithm dfs;
	private final AStarAlgorithm aStar;
	private final GreedyBestFirstAlgorithm greedy;
	private final GridValidationService gridValidationService;
	public AlgorithmComparisonService(BFSAlgorithm bfs,DFSAlgorithm dfs,AStarAlgorithm aStar,GreedyBestFirstAlgorithm greedy,GridValidationService gridValidationService) {
		this.bfs = bfs;
		this.dfs = dfs;
		this.aStar = aStar;
		this.greedy = greedy;
		this.gridValidationService = gridValidationService;
	}
	
	
	public AlgorithmComparisonResponse compareAlgorithms(Grid grid,Cell start,Cell destination) {
		List<AlgorithmPerformanceDTO> list = new ArrayList<>();
		
		gridValidationService.validateGrid(grid,start,destination);
		SearchResult bfsResult = bfs.findPath(grid,start,destination);
		SearchResult dfsResult = dfs.findPath(grid, start, destination);
		SearchResult aStarResult = aStar.findPath(grid, start, destination);
		SearchResult greedyResult = greedy.findPath(grid, start, destination);
		
		list.add(new AlgorithmPerformanceDTO(bfsResult));
		list.add(new AlgorithmPerformanceDTO(dfsResult));
		list.add(new AlgorithmPerformanceDTO(aStarResult));
		list.add(new AlgorithmPerformanceDTO(greedyResult));
		
		AlgorithmPerformanceDTO fastest = list.stream()
	    .min(Comparator.comparingLong(AlgorithmPerformanceDTO::getExecutionTimeNanos)).orElseThrow();
		
		AlgorithmPerformanceDTO leastExplored = list.stream()
				                                   .min(Comparator.comparingInt(AlgorithmPerformanceDTO::getNodesExplored))
				                                   .orElseThrow();
		
		return new AlgorithmComparisonResponse(list,fastest.getAlgorithm(),leastExplored.getAlgorithm());
	}
}
