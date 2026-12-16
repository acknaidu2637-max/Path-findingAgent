package com.pathfinderApplication.PathFinderApplication.Service;

import org.springframework.stereotype.Service;

import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;

@Service
public class GridValidationService {
	public void validateGrid(Grid grid,Cell start,Cell destination) {
		if(!grid.isInside(start)) {
			throw new IllegalArgumentException("Start Cell is outside Grid");
		}
		if(!grid.isInside(destination)) {
			throw new IllegalArgumentException("Destination Cell is outside grid");
		}
		if(grid.isBlocked(start)) {
			throw new IllegalArgumentException("Start Cell cannot be an obstacle");
		}
		if(grid.isBlocked(destination)) {
			throw new IllegalArgumentException("Destination Cell cannot be an obstacle");
		}
		
		validateObstacles(grid,start,destination);
	}
	
	private void validateObstacles(Grid grid,Cell start,Cell destination) {
		for(Cell obstacle : grid.getObstacles()) {
			if(!grid.isInside(obstacle)) {
				throw new IllegalArgumentException("Obstacle is outside grid: " + obstacle);
			}
			if(obstacle.equals(start)) {
				throw new IllegalArgumentException("Start cell cannot be an obstacle");
			}
			
			if(obstacle.equals(destination)) {
				throw new IllegalArgumentException("Destination cell cannot be an obstacle");
			}
		}
	}
}
