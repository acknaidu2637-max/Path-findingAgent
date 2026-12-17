package com.pathfinderApplication.PathFinderApplication.Service;

import org.springframework.stereotype.Service;

import com.pathfinderApplication.PathFinderApplication.dto.GridAnalysisDTO;
import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;

@Service
public class GridAnalysisService {
	GridValidationService gridValidationService;
	public GridAnalysisService(GridValidationService gridValidationService) {
		this.gridValidationService = gridValidationService;
	}
	public GridAnalysisDTO analyzeGrid(Grid grid,Cell start,Cell destination) {
		gridValidationService.validateGrid(grid, start, destination);
		int totalCells = grid.getRows() * grid.getCols();
		int blockedCells = grid.getObstacles().size();
		
		int freeCells = totalCells - blockedCells;
		
		double obstacleDensity = (blockedCells * 100.0)/totalCells;
		
		int manhattanDistance = Math.abs(start.getRow() - destination.getRow()) + Math.abs(start.getCol() - destination.getCol());
		
		double freeCellDensity = freeCells*100/totalCells;
		return new GridAnalysisDTO(totalCells,blockedCells,freeCells,obstacleDensity,manhattanDistance,freeCellDensity);
	}
}
