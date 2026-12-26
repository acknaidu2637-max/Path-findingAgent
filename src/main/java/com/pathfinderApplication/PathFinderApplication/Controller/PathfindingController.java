package com.pathfinderApplication.PathFinderApplication.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pathfinderApplication.PathFinderApplication.Service.AlgorithmComparisonService;
import com.pathfinderApplication.PathFinderApplication.Service.PathfindingService;
import com.pathfinderApplication.PathFinderApplication.dto.AlgorithmComparisonResponse;
import com.pathfinderApplication.PathFinderApplication.dto.CellDTO;
import com.pathfinderApplication.PathFinderApplication.dto.PathfindingRequest;
import com.pathfinderApplication.PathFinderApplication.dto.PathfindingResponse;
import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/pathfinding")
public class PathfindingController {
	
	private final PathfindingService pathfindingService;
	private final AlgorithmComparisonService algorithmComparisonService;
	public PathfindingController(PathfindingService pathfindingService,AlgorithmComparisonService algorithmComparisonService)
	{
		this.pathfindingService = pathfindingService;
		this.algorithmComparisonService = algorithmComparisonService;
	}
	
	@PostMapping("/find")
	public ResponseEntity<PathfindingResponse> findPath(@Valid @RequestBody PathfindingRequest request){
		Grid grid = new Grid(request.getRows(),request.getCols());
		
		Cell start = new Cell(request.getStart().getRow(),request.getStart().getCol());
		Cell destination = new Cell(request.getDestination().getRow(),request.getDestination().getCol());
		
		for(CellDTO obstacle : request.getObstacles()) {
			Cell ob = new Cell(obstacle.getRow(),obstacle.getCol());
			grid.addObstacle(ob);
		}

		
		SearchResult result = pathfindingService.findPath(grid, start, destination, request.getAlgorithm());
		
		PathfindingResponse response = new PathfindingResponse(result);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/compare")
	public ResponseEntity<AlgorithmComparisonResponse> compareAlgorithms(@Valid @RequestBody PathfindingRequest request){
		
		Grid grid = new Grid(request.getRows(),request.getCols());
		
		Cell start = new Cell(request.getStart().getRow(),request.getStart().getCol());
		Cell destination = new Cell(request.getDestination().getRow(),request.getDestination().getCol());
		
		for(CellDTO obstacle : request.getObstacles()) {
			
			Cell ob = new Cell(obstacle.getRow(),obstacle.getCol());
			grid.addObstacle(ob);
		}
		
		AlgorithmComparisonResponse response = algorithmComparisonService.compareAlgorithms(grid, start, destination);
		
		return ResponseEntity.ok(response);
	}
}
