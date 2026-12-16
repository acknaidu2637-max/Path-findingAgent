package com.pathfinderApplication.PathFinderApplication.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;




public class Grid {
	private int rows;
	private int cols;
	
	private Set<Cell> obstacles = new HashSet<>();
	
	public Grid(int rows, int cols) {
		if(rows <= 0 || cols <= 0) {
			throw new IllegalArgumentException("Grid dimenstions must be positive");
		}
		
		this.rows = rows;
		this.cols = cols;
		this.obstacles = new HashSet<>();
	}
	
	public int getRows() {
		return rows;
	}
	
	public int getCols() {
		return cols;
	}
	public Set<Cell> getObstacles(){
		return Collections.unmodifiableSet(obstacles); //To prevent the change or add of obstacles from external code,which bypasses the addObstacle() validations
	} // By adding this we are preventing grid.getObstacles().add(cell),grid.getObstacles.clear() which are external codes from modifying obstacles
	public boolean isInside(Cell cell) {
		
		if(cell == null)
			return false;
		int row = cell.getRow();
		int col = cell.getCol();
		
		if(row >= 0 && col >= 0 && row < rows && col < cols)
			return true;
		
		return false;
	}
	
	public boolean isBlocked(Cell cell) {
		return obstacles.contains(cell);
	}
	
	public List<Cell> getNeighbors(Cell cell){
		List<Cell> neighbors = new ArrayList<>();
		if(!isInside(cell))
			return neighbors;
		int row = cell.getRow();
		int col = cell.getCol();
		
		if(row - 1 >= 0 && !obstacles.contains(new Cell(row - 1,col)))
			neighbors.add(new Cell(row - 1,col));
		if(col - 1 >= 0 && !obstacles.contains(new Cell(row,col - 1)))
			neighbors.add(new Cell(row,col - 1));
		if(row + 1 < rows && !obstacles.contains(new Cell(row + 1,col)))
			neighbors.add(new Cell(row + 1,col));
		if(col + 1 < cols && !obstacles.contains(new Cell(row,col + 1)))
			neighbors.add(new Cell(row,col + 1));
		return neighbors;
	}
	
	public void addObstacle(Cell cell) {
		if(!isInside(cell))
			throw new IllegalArgumentException("Obstacle is outside grid");
		obstacles.add(cell);
	}
	
	public void removeObstacle(Cell cell) {
		if(isInside(cell))
			obstacles.remove(cell);
	}
	
}
